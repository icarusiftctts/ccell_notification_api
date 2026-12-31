package com.example.service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/auth")
public class AuthService {

    @GetMapping("/approved-senders")
    public List<String> getApprovedSenders() {
        return List.of(
                "c-cell@lnmiit.ac.in",
                "c-cell.students@lnmiit.ac.in",
                "24ucs202@lnmiit.ac.in",
                "23ucc506@lnmiit.ac.in",
                "22ucc023@lnmiit.ac.in",
                "23ucc525@lnmiit.ac.in",
                "22uec053@lnmiit.ac.in",
                "23uec563@lnmiit.ac.in",
                "23ume529@lnmiit.ac.in",
                "23ucc623@lnmiit.ac.in",
                "22ucc065@lnmiit.ac.in",
                "23ucs686@lnmiit.ac.in",
                "23uec642@lnmiit.ac.in",
                "23ucc619@lnmiit.ac.in",
                "23ucc577@lnmiit.ac.in",
                "24UCC192@lnmiit.ac.in",
                "24DCS029@lnmiit.ac.in",
                "24uec163@lnmiit.ac.in",
                "24ucs120@lnmiit.ac.in"
        );
    }

    public boolean isAuthorized(String email) {
        return getApprovedSenders().contains(email);
    }
}

