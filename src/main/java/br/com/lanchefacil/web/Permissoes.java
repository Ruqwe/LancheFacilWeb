package br.com.lanchefacil.web;

import br.com.lanchefacil.model.Usuario;
import jakarta.servlet.http.*;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.*;

/** Exige login e aplica as permissões por tipo de usuário. */
@Configuration
public class Permissoes implements WebMvcConfigurer, HandlerInterceptor {
    @Override
    public void addInterceptors(InterceptorRegistry registro) {
        registro.addInterceptor(this).addPathPatterns("/api/**").excludePathPatterns("/api/login", "/api/logout");
    }
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        HttpSession sessao = req.getSession(false);
        Usuario u = sessao == null ? null : (Usuario) sessao.getAttribute("usuario");
        if (u == null) { res.sendError(401); return false; }
        String rota = req.getRequestURI().substring(req.getContextPath().length());
        boolean consulta = req.getMethod().equals("GET") && (rota.equals("/api/produtos") || rota.equals("/api/categorias"));
        boolean atendimento = consulta || rota.startsWith("/api/clientes") || rota.startsWith("/api/pedidos");
        if (u.tipo().equals("dono") || u.tipo().equals("funcionario") && atendimento) return true;
        res.sendError(403);
        return false;
    }
}
