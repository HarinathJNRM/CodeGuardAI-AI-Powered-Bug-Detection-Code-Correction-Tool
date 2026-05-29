async function analyzeCode() {
    const code = document.getElementById("codeInput").value;
    const btn = document.getElementById("analyzeBtn");
    const resultContainer = document.getElementById("result");

    if (!code.trim()) {
        resultContainer.classList.remove("hidden");
        document.getElementById("errorBox").innerHTML  = "Please enter some Java code.";
        document.getElementById("reasonBox").innerHTML = "—";
        document.getElementById("codeBox").innerText   = "";
        return;
    }

    // Loading State
    btn.classList.add("loading");
    btn.disabled = true;
    const btnText = btn.querySelector(".btn-text");
    if (btnText) btnText.textContent = "Analyzing...";

    // Show loading state in boxes
    resultContainer.classList.remove("hidden");
    document.getElementById("errorBox").innerHTML  = "<span class='loading-text'>Analyzing code, please wait...</span>";
    document.getElementById("reasonBox").innerHTML = "<span class='loading-text'>—</span>";
    document.getElementById("codeBox").innerText   = "";

    try {
        const response = await fetch(
            "http://localhost:8080/analyze",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({
                    code: code
                })
            }
        );

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error("Server Error: " + errorText);
        }

        const data = await response.text();
        const parsed = JSON.parse(data);

        document.getElementById("errorBox").innerHTML  = parsed.errorDetails;
        document.getElementById("reasonBox").innerHTML = parsed.reason;
        document.getElementById("codeBox").innerText   = parsed.correctedCode;

    } catch (error) {
        console.error(error);
        document.getElementById("errorBox").innerHTML  = `<span class="err">${error.message}</span>`;
        document.getElementById("reasonBox").innerHTML = "Could not complete analysis due to an error.";
        document.getElementById("codeBox").innerText   = "";
    } finally {
        btn.classList.remove("loading");
        btn.disabled = false;
        if (btnText) btnText.textContent = "Analyze Code";
    }
}

function copyCode() {
    const codeBox = document.getElementById("codeBox");
    const copyBtn = document.getElementById("copyBtn");
    const copyBtnText = document.getElementById("copyBtnText");

    const text = codeBox.innerText;
    if (!text.trim()) return;

    navigator.clipboard.writeText(text).then(() => {
        copyBtn.classList.add("copied");
        copyBtnText.textContent = "Copied!";
        setTimeout(() => {
            copyBtn.classList.remove("copied");
            copyBtnText.textContent = "Copy Code";
        }, 2000);
    }).catch(() => {
        copyBtnText.textContent = "Failed";
        setTimeout(() => { copyBtnText.textContent = "Copy Code"; }, 2000);
    });
}