package ticketmachine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
		// On vérifie que le prix affiché correspond au paramètre passé lors de
		// l'initialisation
		// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
		// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
		// S3 : on n'imprime pas le ticket si le montant inséré est insuffisant
	void doNotPrintTicketIfBalanceIsInsufficient() {
		// GIVEN : une machine avec un prix de 50, on insère un montant insuffisant
		machine.insertMoney(PRICE - 1);

		// WHEN : on tente d'imprimer le ticket
		boolean printed = machine.printTicket();

		// THEN : le ticket n'est pas imprimé, la balance et le total restent inchangés
		assertEquals(false, printed, "Le ticket ne doit pas être imprimé si le montant est insuffisant");
	}

	@Test
		// S4 : on n'imprime pas le ticket si le montant inséré est suffisant
	void doPrintTicketIfBalanceIsSufficient() {
		// GIVEN : une machine avec un prix de 50, on insère un montant insuffisant
		machine.insertMoney(60);

		// WHEN : on tente d'imprimer le ticket
		boolean printed = machine.printTicket();

		// THEN : le ticket n'est pas imprimé, la balance et le total restent inchangés
		assertEquals(true, printed, "Le ticket doit être imprimé si le montant est suffisant");
	}

	@Test
		// S5 : quand on imprime un ticket la balance est décrémenté du prix du ticket
	void balancedecremente() {
		// GIVEN : une machine avec un prix de 50, on insère un montant suffisant
		machine.insertMoney(60);

		// WHEN : on regarde la balance
		machine.printTicket();
		int b = machine.getBalance();

		// THEN : la balance est changé lorsque le montant est suffisant
		assertEquals(10, b, "La balance est décrémenté");
	}

	@Test
		// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void totalIsUpdatedOnlyWhenTicketIsPrinted() {
		// GIVEN : une machine avec un prix de 70
		machine.insertMoney(PRICE + 20);

		// Avant impression, le total collecté doit rester à 0
		assertEquals(0, machine.getTotal(), "Le total ne doit pas changer lors de l'insertion");

		// WHEN : on imprime le ticket
		boolean printed = machine.printTicket();

		// THEN : le ticket est imprimé et le total augmente du prix du ticket
		assertEquals(true, printed, "Le ticket doit être imprimé");
		assertEquals(PRICE, machine.getTotal(), "Le total doit correspondre au prix du ticket imprimé");
	}

	@Test
		// S7 : refund() rend correctement la monnaie
	void refundReturnsCurrentBalance() {
		// GIVEN : un client insère 30 puis 40 (soit 70) pour un ticket à 50
		machine.insertMoney(30);
		machine.insertMoney(40);

		// WHEN : on demande le remboursement
		int refunded = machine.refund();

		// THEN : refund() retourne la balance courante
		assertEquals(70, refunded, "refund() doit retourner le montant de la balance");
	}

	@Test
		// S8 : refund() remet la balance à zéro
	void refundResetsBalanceToZero() {
		// GIVEN : de l'argent a été inséré
		machine.insertMoney(PRICE);

		// WHEN : on appelle refund()
		machine.refund();

		// THEN : la balance est remise à 0
		assertEquals(0, machine.getBalance(), "La balance doit être remise à 0 après refund()");
	}

	@Test
		// S9 : on ne peut pas insérer un montant négatif
	void insertMoneyRejectsNegativeAmount() {
		boolean exceptionThrown = false;
		try {
			machine.insertMoney(-10);
		} catch (IllegalArgumentException e) {
			exceptionThrown = true;
		}
		assertEquals(true, exceptionThrown, "Une IllegalArgumentException aurait dû être levée");
		assertEquals(0, machine.getBalance(), "La balance doit rester à 0");
	}

	@Test
		// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void constructorRejectsNegativePrice() {
		boolean exceptionThrown = false;
		try {
			new TicketMachine(-20);
		} catch (IllegalArgumentException e) {
			exceptionThrown = true;
		}
		assertEquals(true, exceptionThrown, "Une IllegalArgumentException aurait dû être levée pour un prix négatif");
	}
}
