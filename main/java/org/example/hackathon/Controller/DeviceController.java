package org.example.hackathon.Controller;


import jakarta.validation.Valid;
import org.example.hackathon.model.Device;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("devices")
public class DeviceController {
    private List<Device> deviceList = new ArrayList<>();
    private Long nextId= 4L;

    public DeviceController(){
        deviceList.add(new Device(1L, "Máy chiếu", "Sony", 45000.0));
        deviceList.add(new Device(2L, "Máy tính", "Sony", 55000.0));
        deviceList.add(new Device(3L, "Máy giặt", "Sony", 65000.0));
    }

    @GetMapping
    public String listDevices(Model model){
        model.addAttribute("devices", deviceList);
        return "device-list";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("devices", new Device());
        return "device-form";
    }

    @PostMapping
    public String addDevice(@Valid @ModelAttribute("device") Device device,BindingResult bindingResult, Model model){
        if(bindingResult.hasErrors()){
            model.addAttribute("device", device);
            return "device-form";
        }
        device.setId(nextId++);
        deviceList.add(device);
        return "redirect:/devices";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id,Model model){
        Device device = deviceList.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
        if(device == null){
            return "redirect:/devices";
        }
        model.addAttribute("device",device);
        return "device-edit";
    }

    @PostMapping("/update/{id}")
    public String updateDevice(@PathVariable Long id,@Valid @ModelAttribute("device") Device device, BindingResult bindingResult,Model model){
        if(bindingResult.hasErrors()){
            model.addAttribute("device", device);
            return "device-edit";
        }

        Device existing = deviceList.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
        if(existing != null){
            existing.setDeviceName(device.getDeviceName());
            existing.setBrand(device.getBrand());
            existing.setPrice(device.getPrice());
        }
        return "redirect:/devices";
    }

    @GetMapping("/delete/{id}")
    public String deteleDevice(@PathVariable Long id) {
        deviceList.removeIf(d -> d.getId().equals(id));
        return "redirect:/devices";
    }
}
