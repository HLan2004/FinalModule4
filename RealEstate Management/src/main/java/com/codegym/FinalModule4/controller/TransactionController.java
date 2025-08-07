package com.codegym.FinalModule4.controller;

import com.codegym.FinalModule4.model.Transaction;
import com.codegym.FinalModule4.service.CustomerService;
import com.codegym.FinalModule4.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private CustomerService customerService;

    @GetMapping
    public String list(Model model) {
        List<Transaction> list = transactionService.findAll();
        model.addAttribute("transactions", list);
        return "transaction/list";
    }

    @GetMapping("/create")
    public String showCreate(Model model) {
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("customers", customerService.findAll());
        return "transaction/create";
    }

    @PostMapping("/save")
    public String save(
            @ModelAttribute("transaction") @Valid Transaction transaction,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("customers", customerService.findAll());
            return "transaction/create";
        }

        transactionService.save(transaction);
        return "redirect:/transactions";
    }


    @GetMapping("/{id}")
    public String detail(@PathVariable("id") String id, Model model) {
        Transaction transaction = transactionService.findById(id);
        if (transaction == null) {
            return "redirect:/transactions";
        }
        model.addAttribute("transaction", transaction);
        return "transaction/detail";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") String id) {
        transactionService.deleteById(id);
        return "redirect:/transactions";
    }

    @GetMapping("/search")
    public String search(@RequestParam(value = "name", required = false) String name,
                         @RequestParam(value = "serviceType", required = false) String serviceType,
                         Model model) {
        List<Transaction> result = transactionService.search(name, serviceType);
        model.addAttribute("transactions", result);
        model.addAttribute("searchName", name);
        model.addAttribute("searchServiceType", serviceType);
        return "transaction/list";
    }
}
