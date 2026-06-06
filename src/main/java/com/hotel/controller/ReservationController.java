package com.hotel.controller;

import com.hotel.dto.ReservationDTO;
import com.hotel.model.*;
import com.hotel.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final RoomService roomService;
    private final CustomerService customerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("reservations", reservationService.findAll());
        return "reservations/list";
    }

    @GetMapping("/create")
    public String createForm(Model model,
                             @RequestParam(required = false) Long roomId) {
        model.addAttribute("reservationDTO", new ReservationDTO());
        model.addAttribute("rooms", roomService.findAvailableRooms());
        model.addAttribute("customers", customerService.findAll());
        if (roomId != null) {
            model.addAttribute("selectedRoomId", roomId);
        }
        return "reservations/create";
    }

    @PostMapping
    public String create(@ModelAttribute ReservationDTO dto, RedirectAttributes ra) {
        try {
            reservationService.create(dto);
            ra.addFlashAttribute("success", "预订创建成功");
            return "redirect:/reservations";
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/reservations/create";
        }
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("reservation", reservationService.findById(id));
        return "reservations/detail";
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable Long id, RedirectAttributes ra) {
        try {
            reservationService.cancel(id);
            ra.addFlashAttribute("success", "预订已取消");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/reservations";
    }

    @PostMapping("/{id}/complete")
    public String complete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            reservationService.complete(id);
            ra.addFlashAttribute("success", "预订已标记为完成");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/reservations";
    }
}