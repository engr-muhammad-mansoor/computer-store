package com.example.demo.controllers;

import com.example.demo.domain.InhousePart;
import com.example.demo.service.InhousePartService;
import com.example.demo.service.InhousePartServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import javax.validation.Valid;

/**
 *
 */
@Controller
public class AddInhousePartController {
    @Autowired
    private ApplicationContext context;

    @GetMapping("/showFormAddInPart")
    public String showFormAddInhousePart(Model theModel) {
        InhousePart inhousepart = new InhousePart();
        theModel.addAttribute("inhousepart", inhousepart);
        return "InhousePartForm";
    }

    @PostMapping("/showFormAddInPart")
    public String submitForm(@Valid @ModelAttribute("inhousepart") InhousePart part, BindingResult theBindingResult, Model theModel) {
        // Add the part to the model
        theModel.addAttribute("inhousepart", part);

        // Check for validation errors
        if (theBindingResult.hasErrors()) {
            return "InhousePartForm";
        } else {
            // Retrieve the service bean
            InhousePartService repo = context.getBean(InhousePartServiceImpl.class);

            // Find the existing part by partId and name
            InhousePart existingPart = repo.findByPartIdAndNameIgnoreCase(part.getPartId(), part.getName());

            if (existingPart != null) {
                // Update existing part's inventory and products
                int updatedInventory = existingPart.getInv() + part.getInv();
                existingPart.setInv(updatedInventory);

                // Merge the products from the existing part to the submitted part
                part.getProducts().addAll(existingPart.getProducts());

                // Update the submitted part with the merged products and updated inventory
                part.setProducts(existingPart.getProducts());
                part.setInv(updatedInventory);

                // Update the existing part in the repository
                repo.save(existingPart);
            } else {
                // Save the new part if it doesn't exist already
                repo.save(part);
            }

            return "confirmationaddpart";
        }
    }


}
