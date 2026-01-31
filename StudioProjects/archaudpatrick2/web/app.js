const patientForm = document.getElementById("patient-form");
const reservationForm = document.getElementById("reservation-form");
const patientList = document.getElementById("patient-list");
const reservationList = document.getElementById("reservation-list");
const patientSelect = reservationForm.querySelector("select[name='patient']");
const downloadButton = document.getElementById("download-json");
const importInput = document.getElementById("import-json");
const reloadButton = document.getElementById("reload-json");
const clearButton = document.getElementById("clear-data");
const dataStatus = document.getElementById("data-status");

const STORAGE_KEY = "claritycareData";
const DATA_URL = "data.json";

let patients = [];
let reservations = [];
let nextPatientId = 1;
let nextReservationId = 1;

function saveData() {
  const payload = {
    patients,
    reservations,
    nextPatientId,
    nextReservationId,
  };
  localStorage.setItem(STORAGE_KEY, JSON.stringify(payload));
}

function setStatus(message) {
  if (!dataStatus) {
    return;
  }
  dataStatus.textContent = message;
}

function loadDataFromObject(data) {
  patients = Array.isArray(data.patients) ? data.patients : [];
  reservations = Array.isArray(data.reservations) ? data.reservations : [];
  nextPatientId = Number(data.nextPatientId) || getNextId(patients);
  nextReservationId =
    Number(data.nextReservationId) || getNextId(reservations);
}

function getNextId(items) {
  return items.reduce((max, item) => Math.max(max, item.id || 0), 0) + 1;
}

async function initData() {
  const stored = localStorage.getItem(STORAGE_KEY);
  if (stored) {
    try {
      loadDataFromObject(JSON.parse(stored));
      setStatus("Loaded from browser storage.");
      return;
    } catch (error) {
      localStorage.removeItem(STORAGE_KEY);
    }
  }

  await reloadFromJson(true);
}

async function reloadFromJson(isInitial) {
  try {
    const response = await fetch(DATA_URL);
    if (!response.ok) {
      throw new Error("Failed to load JSON");
    }
    const data = await response.json();
    loadDataFromObject(data);
    saveData();
    setStatus(isInitial ? "Loaded from data.json." : "Reloaded from data.json.");
  } catch (error) {
    loadDataFromObject({});
    if (isInitial) {
      setStatus(
        "Could not load data.json. Use Import JSON or open with a local server."
      );
    } else {
      setStatus("Reload failed. Check data.json or run a local server.");
    }
  }
}

function renderPatients() {
  patientList.innerHTML = "";
  if (patients.length === 0) {
    patientList.innerHTML = "<p class='muted'>No patients yet.</p>";
  } else {
    patients.forEach((patient) => {
      const item = document.createElement("div");
      item.className = "list-item";
      item.innerHTML = `
        <h3>${patient.name}</h3>
        ${patient.phone ? `<div class="muted">Phone: ${patient.phone}</div>` : ""}
        ${patient.notes ? `<div class="muted">Notes: ${patient.notes}</div>` : ""}
      `;
      patientList.appendChild(item);
    });
  }

  patientSelect.innerHTML = "";
  if (patients.length === 0) {
    const option = document.createElement("option");
    option.textContent = "Add a patient first";
    option.disabled = true;
    option.selected = true;
    patientSelect.appendChild(option);
  } else {
    patients.forEach((patient) => {
      const option = document.createElement("option");
      option.value = String(patient.id);
      option.textContent = patient.name;
      patientSelect.appendChild(option);
    });
  }
}

function renderReservations() {
  reservationList.innerHTML = "";
  if (reservations.length === 0) {
    reservationList.innerHTML = "<p class='muted'>No reservations yet.</p>";
    return;
  }

  reservations.forEach((reservation) => {
    const patient = patients.find((p) => p.id === reservation.patientId);
    const item = document.createElement("div");
    item.className = "list-item";
    item.innerHTML = `
      <h3>${patient ? patient.name : "Unknown patient"}</h3>
      <div class="muted">${reservation.date} at ${reservation.time}</div>
      ${reservation.reason ? `<div class="muted">Reason: ${reservation.reason}</div>` : ""}
      <div class="muted">Status: ${reservation.status}</div>
    `;
    reservationList.appendChild(item);
  });
}

patientForm.addEventListener("submit", (event) => {
  event.preventDefault();
  const formData = new FormData(patientForm);
  const name = String(formData.get("name") || "").trim();
  const phone = String(formData.get("phone") || "").trim();
  const notes = String(formData.get("notes") || "").trim();

  if (!name) {
    return;
  }

  patients.push({
    id: nextPatientId++,
    name,
    phone,
    notes,
  });

  patientForm.reset();
  renderPatients();
  saveData();
  setStatus("Patient added.");
});

reservationForm.addEventListener("submit", (event) => {
  event.preventDefault();
  const formData = new FormData(reservationForm);
  const patientId = Number(formData.get("patient"));
  const date = String(formData.get("date") || "").trim();
  const time = String(formData.get("time") || "").trim();
  const reason = String(formData.get("reason") || "").trim();

  if (!patientId || !date || !time) {
    return;
  }

  reservations.push({
    id: nextReservationId++,
    patientId,
    date,
    time,
    reason,
    status: "Scheduled",
  });

  reservationForm.reset();
  renderReservations();
  saveData();
  setStatus("Reservation added.");
});

downloadButton.addEventListener("click", () => {
  const payload = {
    patients,
    reservations,
    nextPatientId,
    nextReservationId,
  };
  const blob = new Blob([JSON.stringify(payload, null, 2)], {
    type: "application/json",
  });
  const url = URL.createObjectURL(blob);
  const link = document.createElement("a");
  link.href = url;
  link.download = "claritycare-data.json";
  document.body.appendChild(link);
  link.click();
  link.remove();
  URL.revokeObjectURL(url);
  setStatus("JSON downloaded.");
});

importInput.addEventListener("change", (event) => {
  const file = event.target.files[0];
  if (!file) {
    return;
  }

  const reader = new FileReader();
  reader.onload = () => {
    try {
      const data = JSON.parse(reader.result);
      loadDataFromObject(data);
      renderPatients();
      renderReservations();
      saveData();
      setStatus("JSON imported.");
    } catch (error) {
      alert("Invalid JSON file.");
    }
  };
  reader.readAsText(file);
  importInput.value = "";
});

reloadButton.addEventListener("click", () => {
  reloadFromJson(false).then(() => {
    renderPatients();
    renderReservations();
  });
});

clearButton.addEventListener("click", () => {
  if (!confirm("Clear all patients and reservations?")) {
    return;
  }
  patients = [];
  reservations = [];
  nextPatientId = 1;
  nextReservationId = 1;
  saveData();
  renderPatients();
  renderReservations();
  setStatus("All data cleared.");
});

initData().then(() => {
  renderPatients();
  renderReservations();
});
