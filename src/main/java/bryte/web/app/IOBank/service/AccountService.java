package bryte.web.app.IOBank.service;

import bryte.web.app.IOBank.dto.AccountDto;
import bryte.web.app.IOBank.entity.Account;
import bryte.web.app.IOBank.entity.User;
import bryte.web.app.IOBank.repository.AccountRepository;
import bryte.web.app.IOBank.service.helper.AccountHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private final AccountHelper accountHelper;

    /**
     * Creates a new account for the given user.
     *
     * @param accountDto The account details.
     * @param user       The user who owns the account.
     * @return The created account.
     * @throws Exception If any error occurs during account creation.
     */
    public Account createAccount(AccountDto accountDto, User user) throws Exception {
        return accountHelper.createAccount(accountDto, user);
    }

    /**
     * Retrieves all accounts owned by the user with the given uid.
     *
     * @param uid The unique identifier of the user.
     * @return A list of accounts owned by the user.
     */
    public List<Account> getUserAccounts(String uid) {
        return accountRepository.findAllByOwnerUid(uid);
    }
}