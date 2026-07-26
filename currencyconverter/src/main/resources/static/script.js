const API_BASE_URL = "http://localhost:8083/api/currency";
const API_KEY = "test-new-key-123"; 

function convertCurrency() {
    const amount = document.getElementById("amount").value;
    const fromCurrency = document.getElementById("fromCurrency").value;
    const toCurrency = document.getElementById("toCurrency").value;

    
    fetch(`${API_BASE_URL}/convert?amount=${amount}&from=${fromCurrency}&to=${toCurrency}`, {
        method: "POST",
        headers: { 
            "X-API-KEY": API_KEY, 
            "Content-Type": "application/json" 
        }
    })
    .then(res => {
        if (!res.ok) {
            
            return res.text().then(text => { throw new Error(text); });
        }
        return res.json();
    })
    .then(data => {
        document.getElementById("result").innerText = 
            `${data.amount} ${data.fromCurrency} = ${data.convertedAmount} ${data.toCurrency}`;
        loadHistory();
    })
    .catch(err => {
        console.error("Error:", err);
        
        document.getElementById("result").innerText = "Error: " + err.message;
    });
}

function loadHistory() {
    fetch(`${API_BASE_URL}/history`, { headers: { "X-API-KEY": API_KEY } })
    .then(res => res.ok ? res.json() : [])
    .then(data => displayHistory(data))
    .catch(err => console.error("History Error:", err));
}

function filterHistory() {
    const from = document.getElementById("filterFrom").value;
    const to = document.getElementById("filterTo").value;
    fetch(`${API_BASE_URL}/history/filter?from=${from}&to=${to}`, { headers: { "X-API-KEY": API_KEY } })
    .then(res => res.ok ? res.json() : [])
    .then(data => displayHistory(data))
    .catch(err => console.error("Filter Error:", err));
}

function displayHistory(data) {
    const tbody = document.getElementById("historyBody");
    if (!tbody) return;
    tbody.innerHTML = "";
    
    if (Array.isArray(data) && data.length > 0) {
        data.forEach(item => {
            tbody.innerHTML += `<tr>
                <td>${item.amount || '0'}</td>
                <td>${item.fromCurrency || '-'}</td>
                <td>${item.toCurrency || '-'}</td>
                <td>${item.convertedAmount || '0'}</td>
                <td>${item.timestamp ? new Date(item.timestamp).toLocaleString() : 'N/A'}</td>
            </tr>`;
        });
    } else {
        tbody.innerHTML = "<tr><td colspan='5'>No history available.</td></tr>";
    }
}