package com.hotel.controller;

import com.hotel.dto.PaymentDTO;
import com.hotel.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;
    private final ReservationService reservationService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("payments", paymentService.findAll());
        return "payments/list";
    }

    @GetMapping("/create")
    public String createForm(Model model,
                             @RequestParam(required = false) Long reservationId) {
        PaymentDTO dto = new PaymentDTO();
        if (reservationId != null) {
            dto.setReservationId(reservationId);
            dto.setAmount(reservationService.findById(reservationId).getTotalPrice());
        }
        model.addAttribute("paymentDTO", dto);
        model.addAttribute("reservations", reservationService.findAll());
        return "payments/create";
    }

    @PostMapping
    public String create(@ModelAttribute PaymentDTO dto, RedirectAttributes ra) {
        try {
            paymentService.create(dto);
            ra.addFlashAttribute("success", "支付成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/payments/create";
        }
        return "redirect:/payments";
    }
}