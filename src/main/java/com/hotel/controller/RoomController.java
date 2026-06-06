package com.hotel.controller;

import com.hotel.dto.RoomDTO;
import com.hotel.model.Room;
import com.hotel.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public String list(Model model,
                       @RequestParam(required = false) String type,
                       @RequestParam(required = false) Integer capacity) {
        List<Room> rooms;
        if (type != null && !type.isEmpty()) {
            rooms = roomService.findByType(type);
        } else if (capacity != null) {
            rooms = roomService.findByCapacity(capacity);
        } else {
            rooms = roomService.findAvailableRooms();
        }
        model.addAttribute("rooms", rooms);
        model.addAttribute("selectedType", type);
        model.addAttribute("selectedCapacity", capacity);
        return "rooms/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Room room = roomService.findById(id);
        model.addAttribute("room", room);
        return "rooms/detail";
    }

    @GetMapping("/admin")
    public String adminList(Model model) {
        model.addAttribute("rooms", roomService.findAll());
        return "rooms/admin-list";
    }

    @GetMapping("/admin/new")
    public String createForm(Model model) {
        model.addAttribute("roomDTO", new RoomDTO());
        return "rooms/admin-form";
    }

    @PostMapping("/admin")
    public String create(@ModelAttribute RoomDTO dto, RedirectAttributes ra) {
        try {
            roomService.create(dto);
            ra.addFlashAttribute("success", "房间创建成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/rooms/admin";
    }

    @GetMapping("/admin/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Room room = roomService.findById(id);
        RoomDTO dto = RoomDTO.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .roomType(room.getRoomType())
                .price(room.getPrice())
                .capacity(room.getCapacity())
                .floor(room.getFloor())
                .description(room.getDescription())
                .imageUrl(room.getImageUrl())
                .available(room.getAvailable())
                .build();
        model.addAttribute("roomDTO", dto);
        return "rooms/admin-form";
    }

    @PostMapping("/admin/{id}")
    public String update(@PathVariable Long id, @ModelAttribute RoomDTO dto, RedirectAttributes ra) {
        try {
            roomService.update(id, dto);
            ra.addFlashAttribute("success", "房间更新成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/rooms/admin";
    }

    @PostMapping("/admin/{id}/toggle")
    public String toggle(@PathVariable Long id, RedirectAttributes ra) {
        roomService.toggleAvailability(id);
        ra.addFlashAttribute("success", "房间状态已切换");
        return "redirect:/rooms/admin";
    }

    @PostMapping("/admin/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            roomService.delete(id);
            ra.addFlashAttribute("success", "房间已删除");
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/rooms/admin";
    }
}