package org.example.miniproject.controller;

import jakarta.validation.Valid;
import org.example.miniproject.model.GameItem;
import org.example.miniproject.repository.GameItemRepository;
import org.example.miniproject.repository.RarityRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.UUID;

public class GameController {
    private final GameItemRepository gameItemRepository;
    private final RarityRepository rarityRepository;
    private final String UPLOAD_DIR = "upload/";

    public GameController(GameItemRepository gameItemRepository, RarityRepository rarityRepository) {
        this.gameItemRepository = gameItemRepository;
        this.rarityRepository = rarityRepository;
        new File(UPLOAD_DIR).mkdirs();
    }

    @GetMapping("/")
    public String list(Model model, @RequestParam(defaultValue = "0") int page){
        var pageResult = gameItemRepository.findAll(PageRequest.of(page, 5));
        model.addAttribute("gameItems", pageResult.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageResult.getTotalPages());
        model.addAttribute("rarities", rarityRepository.findAll());
        model.addAttribute("gameItem", new GameItem());
        return "index";
    }

    @GetMapping("/add")
    public String add(@Valid @ModelAttribute GameItem gameItem, BindingResult result, @RequestParam("file") MultipartFile file, RedirectAttributes ra){
        if(result.hasErrors()){
            return "index";
        }
        try {
            if (!file.isEmpty()) {
                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                file.transferTo(new File(UPLOAD_DIR + fileName));
                gameItem.setItemImage(fileName);
            } else {
                gameItem.setItemImage("default.jpg");
            }
            gameItemRepository.save(gameItem);
            ra.addFlashAttribute("message", "Thêm thành công");
        }catch (Exception e){
            ra.addFlashAttribute("error", "Lỗi " + e.getMessage());
        }
        return "redirect:/";
    }

    @GetMapping("edit/{id}")
    public String edit(@PathVariable Long id, Model model){
        gameItemRepository.findById(id).ifPresent(item -> {
            model.addAttribute("gameItem", item);
        });
        model.addAttribute("rarities", rarityRepository.findAll());
        return "index";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute GameItem gameItem,BindingResult result, RedirectAttributes ra){
        if(result.hasErrors()){
            return "index";
        }
        gameItemRepository.save(gameItem);
        ra.addFlashAttribute("message","Cập nhật thành công");
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,RedirectAttributes ra){
        try{
            gameItemRepository.deleteById(id);
            ra.addFlashAttribute("message","Xóa thành công");
        }catch(Exception e){
            ra.addFlashAttribute("error", "Không xóa được");
        }
        return "redirect:/";
    }
}
