package com.tecsup.evaluacion02.aspect;
import com.tecsup.evaluacion02.service.AuditoriaService;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditoriaAspect {
    @Autowired
    private AuditoriaService auditoriaService;

    @Autowired
    private HttpServletRequest request;

    // =====================
    // UTILIDAD
    // =====================

    private String obtenerUsuario() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated()) {
            return auth.getName();
        }
        return "ANONIMO";
    }

    // =====================
    // CLIENTES
    // =====================

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.ClienteService.guardar(..))")
    public void auditarGuardarCliente(JoinPoint joinPoint) {
        auditoriaService.registrar(
                "CREAR_CLIENTE",
                joinPoint.getSignature().getName(),
                obtenerUsuario()
        );
    }

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.ClienteService.actualizar(..))")
    public void auditarActualizarCliente(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        auditoriaService.registrar(
                "ACTUALIZAR_CLIENTE",
                joinPoint.getSignature().getName() + " ID: " + args[0],
                obtenerUsuario()
        );
    }

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.ClienteService.eliminar(..))")
    public void auditarEliminarCliente(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        auditoriaService.registrar(
                "ELIMINAR_CLIENTE",
                joinPoint.getSignature().getName() + " ID: " + args[0],
                obtenerUsuario()
        );
    }

    // =====================
    // PRODUCTOS
    // =====================

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.ProductoService.guardar(..))")
    public void auditarGuardarProducto(JoinPoint joinPoint) {
        auditoriaService.registrar(
                "CREAR_PRODUCTO",
                joinPoint.getSignature().getName(),
                obtenerUsuario()
        );
    }

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.ProductoService.actualizar(..))")
    public void auditarActualizarProducto(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        auditoriaService.registrar(
                "ACTUALIZAR_PRODUCTO",
                joinPoint.getSignature().getName() + " ID: " + args[0],
                obtenerUsuario()
        );
    }

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.ProductoService.eliminar(..))")
    public void auditarEliminarProducto(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        auditoriaService.registrar(
                "ELIMINAR_PRODUCTO",
                joinPoint.getSignature().getName() + " ID: " + args[0],
                obtenerUsuario()
        );
    }

    // =====================
    // PEDIDOS
    // =====================

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.PedidoService.registrar(..))")
    public void auditarRegistrarPedido(JoinPoint joinPoint) {
        auditoriaService.registrar(
                "CREAR_PEDIDO",
                joinPoint.getSignature().getName(),
                obtenerUsuario()
        );
    }

    @AfterReturning("execution(* com.tecsup.evaluacion02.service.PedidoService.eliminar(..))")
    public void auditarEliminarPedido(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        auditoriaService.registrar(
                "ELIMINAR_PEDIDO",
                joinPoint.getSignature().getName() + " ID: " + args[0],
                obtenerUsuario()
        );
    }
}
