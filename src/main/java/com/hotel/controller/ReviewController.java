package com.hotel.controller;

import com.hotel.dto.ReviewDTO;
import com.hotel.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final RoomService roomService;
    private final CustomerService customerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reviews", reviewService.findAll());
        return "reviews/list";
    }

    @GetMapping("/room/{roomId}")
    public String roomReviews(@PathVariable Long roomId, Model model) {
        model.addAttribute("reviews", reviewService.findByRoomId(roomId));
        model.addAttribute("room", roomService.findById(roomId));
        return "reviews/room-list";
    }

    @GetMapping("/create")
    public String createForm(Model model,
                             @RequestParam(required = false) Long roomId) {
        ReviewDTO dto = new ReviewDTO();
        if (roomId != null) {
            dto.setRoomId(roomId);
        }
        model.addAttribute("reviewDTO", dto);
        model.addAttribute("rooms", roomService.findAll());
        model.addAttribute("customers", customerService.findAll());
        return "reviews/create";
    }

    @PostMapping
    public String create(@ModelAttribute ReviewDTO dto, RedirectAttributes ra) {
        try {
            reviewService.create(dto);
            ra.addFlashAttribute("success", "评价提交成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/reviews/create";
        }
        return "redirect:/reviews";
    }
}