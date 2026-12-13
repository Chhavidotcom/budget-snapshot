const form = document.querySelector("#transaction-form");
const transactionList = document.querySelector("#transaction-list");
const emptyState = document.querySelector("#empty-state");
const categoryFilter = document.querySelector("#category-filter");
let cachedTransactions = [];

function formatMoney(value) {
    return `$${Number(value).toFixed(2)}`;
}

async function loadDashboard() {
    const [transactionsResponse, summaryResponse] = await Promise.all([
        fetch("/api/transactions"),
        fetch("/api/summary")
    ]);

    cachedTransactions = await transactionsResponse.json();
    const summary = await summaryResponse.json();

    document.querySelector("#income-total").textContent = formatMoney(summary.income);
    document.querySelector("#expense-total").textContent = formatMoney(summary.expenses);
    document.querySelector("#balance-total").textContent = formatMoney(summary.balance);

    renderFilteredTransactions();
}

function renderFilteredTransactions() {
    const selectedCategory = categoryFilter.value;
    const visibleTransactions = selectedCategory === "ALL"
        ? cachedTransactions
        : cachedTransactions.filter(transaction => transaction.category === selectedCategory);

    renderTransactions(visibleTransactions);
}

function renderTransactions(transactions) {
    transactionList.innerHTML = "";
    emptyState.hidden = transactions.length > 0;

    for (const transaction of transactions) {
        const item = document.createElement("li");
        item.className = `transaction ${transaction.type.toLowerCase()}`;

        const details = document.createElement("div");
        details.className = "transaction-details";

        const description = document.createElement("strong");
        description.textContent = transaction.description;

        const metadata = document.createElement("span");
        metadata.textContent = `${transaction.category} · ${transaction.type === "INCOME" ? "Income" : "Expense"}`;

        const amount = document.createElement("span");
        amount.className = "transaction-amount";
        amount.textContent = `${transaction.type === "INCOME" ? "+" : "-"}${formatMoney(transaction.amount)}`;

        details.append(description, metadata);
        item.append(details, amount);
        transactionList.append(item);
    }
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const payload = {
        description: document.querySelector("#description").value.trim(),
        category: document.querySelector("#category").value,
        type: document.querySelector("#type").value,
        amount: document.querySelector("#amount").value
    };

    const response = await fetch("/api/transactions", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(payload)
    });

    if (!response.ok) {
        window.alert("The transaction could not be saved.");
        return;
    }

    form.reset();
    await loadDashboard();
});

categoryFilter.addEventListener("change", renderFilteredTransactions);
loadDashboard();