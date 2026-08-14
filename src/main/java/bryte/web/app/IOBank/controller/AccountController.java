package bryte.web.app.IOBank.controller;

import bryte.web.app.IOBank.dto.AccountDto;
import bryte.web.app.IOBank.entity.Account;
import bryte.web.app.IOBank.entity.Transaction;
import bryte.web.app.IOBank.entity.User;
import bryte.web.app.IOBank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping ("/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    /**
     * Creates a new account for the authenticated user.
     *
     * @param accountDto     The details of the new account.
     * @param authentication The current authentication context.
     * @return The created account.
     * @throws Exception If an error occurs during account creation.
     */
    @PostMapping
    public ResponseEntity<Account> createAccount(
            @RequestBody AccountDto accountDto, Authentication authentication
    ) throws Exception {
        var user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(accountService.createAccount(accountDto, user));
    }

    /**
     * Retrieves a list of accounts associated with the authenticated user.
     *
     * @param authentication The current authentication context.
     * @return The list of user accounts.
     */
    @GetMapping
    public ResponseEntity<List<Account>> getUserAccounts(Authentication authentication) {
        var user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(accountService.getUserAccounts(user.getUid()));
    }

    @PostMapping ("/transfer")
    public ResponseEntity<Transaction> transferFunds(@RequestBody TransferDto TransferDto, Authentication authentication) {
        var user = (User) authentication.getPrincipal();
        return ResponseEntity.ok(accountService.transferFunds(transferDto, user));
    }

}