package com.Tienda_Virtual.Tienda_Virtual.controller;

import java.io.IOException;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import com.Tienda_Virtual.Tienda_Virtual.model.Producto;
import com.Tienda_Virtual.Tienda_Virtual.model.Usuario;
import com.Tienda_Virtual.Tienda_Virtual.service.IUsuarioService;
import com.Tienda_Virtual.Tienda_Virtual.service.ProductoService;
import com.Tienda_Virtual.Tienda_Virtual.service.UploadFileService;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final Logger log = LoggerFactory.getLogger(ProductoController.class);
    @Autowired
    private ProductoService productoService;

    @Autowired
    private UploadFileService upload;

    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("")
    public String show(Model model, HttpSession session) {
        String rol = (String) session.getAttribute("tipo");
    if (rol == null || !rol.equals("ADMIN")) {
        return "redirect:/";
    }

    model.addAttribute("productos", productoService.findAll());
    return "productos/show";
    }

    @GetMapping("/create")
    public String create() {
        return "productos/create";
    }

    @PostMapping("/save")
    public String save(Producto producto, @RequestParam("img") MultipartFile file, HttpSession session)
            throws IOException {
        log.info("Este es el objeto  producto {}", producto);
        Usuario u = usuarioService.finById(Integer.parseInt(session.getAttribute("idusuario").toString())).get();
        producto.setUsuario(u);
        if (producto.getId() == null) {
            String nombreImagen = upload.saveImage(file);
            producto.setImagen(nombreImagen);
        } else {

        }
        productoService.Save(producto);
        return "redirect:/productos";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        Producto producto = new Producto();
        Optional<Producto> OptionalProducto = productoService.get(id);
        producto = OptionalProducto.get();
        log.info("Producto Buscado: {}", producto);
        model.addAttribute("producto", producto);
        return "productos/edit";
    }

    @PostMapping("/update")
    public String update(Producto producto, @RequestParam("img") MultipartFile file) throws IOException {
        Producto p = new Producto();
        p = productoService.get(producto.getId()).get();
        if (file.isEmpty()) {

            producto.setImagen(p.getImagen());
        } else {

            if (!p.getImagen().equals("LogoUTP.png")) {
                upload.deleteImage(p.getImagen());
            }
            String nombreImagen = upload.saveImage(file);
            producto.setImagen(nombreImagen);
        }
        producto.setUsuario(p.getUsuario());
        productoService.update(producto);
        return "redirect:/productos";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        Producto p = new Producto();
        p = productoService.get(id).get();
        if (!p.getImagen().equals("LogoUTP.png")) {
            upload.deleteImage(p.getImagen());
        }
        productoService.delete(id);
        return "redirect:/productos";
    }
}
