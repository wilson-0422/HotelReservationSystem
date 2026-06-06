package com.hotel.controller;

import com.hotel.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class DashboardController {

    private final RoomService roomService;
    private final ReservationService reservationService;
    private final CustomerService customerService;
    private final PaymentService paymentService;
    private final ReviewService reviewService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        long totalRooms = roomService.findAll().size();
        long availableRooms = roomService.findAvailableRooms().size();
        long totalReservations = reservationService.findAll().size();
        long totalCustomers = customerService.findAll().size();
        long totalPayments = paymentService.findAll().size();
        long totalReviews = reviewService.findAll().size();

        model.addAttribute("totalRooms", totalRooms);
        model.addAttribute("availableRooms", availableRooms);
        model.addAttribute("totalReservations", totalReservations);
        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("totalPayments", totalPayments);
        model.addAttribute("totalReviews", totalReviews);

        return "admin/dashboard";
    }
}