const demands = [
  {
    id: "D-1024",
    patientName: "Amelie Dupont",
    reason: "Chest discomfort",
    requestedDate: "Today 14:30",
    priority: "High",
    status: "Awaiting",
  },
  {
    id: "D-1025",
    patientName: "Jean Martin",
    reason: "Blood pressure review",
    requestedDate: "Today 16:15",
    priority: "Medium",
    status: "Scheduled",
  },
  {
    id: "D-1026",
    patientName: "Sofia Laurent",
    reason: "Diabetes follow-up",
    requestedDate: "Tomorrow 09:00",
    priority: "Low",
    status: "Pending",
  },
];

const followUps = [
  {
    id: "F-451",
    patientName: "Hugo Bernard",
    lastVisit: "Jan 18",
    nextVisit: "Feb 02",
    carePlan: "Respiratory therapy adjustment",
    risk: "Medium",
  },
  {
    id: "F-452",
    patientName: "Lina Petit",
    lastVisit: "Jan 22",
    nextVisit: "Jan 31",
    carePlan: "Post-op wound check",
    risk: "High",
  },
  {
    id: "F-453",
    patientName: "Noah Robert",
    lastVisit: "Jan 10",
    nextVisit: "Feb 10",
    carePlan: "Medication adherence review",
    risk: "Low",
  },
];

const demandContainer = document.getElementById("demands");
const followUpContainer = document.getElementById("followups");

const renderDemand = (demand) => `
  <div class="card">
    <div class="card-header">
      <div>
        <h3>${demand.patientName}</h3>
        <span>${demand.reason}</span>
      </div>
      <div class="pill">${demand.priority}</div>
    </div>
    <div class="meta">
      <div><span>Requested</span><strong>${demand.requestedDate}</strong></div>
      <div><span>Status</span><strong>${demand.status}</strong></div>
      <div><span>ID</span><strong>${demand.id}</strong></div>
    </div>
  </div>
`;

const renderFollowUp = (followUp) => `
  <div class="card">
    <div class="card-header">
      <div>
        <h3>${followUp.patientName}</h3>
        <span>${followUp.carePlan}</span>
      </div>
      <div class="pill">${followUp.risk}</div>
    </div>
    <div class="meta">
      <div><span>Last visit</span><strong>${followUp.lastVisit}</strong></div>
      <div><span>Next visit</span><strong>${followUp.nextVisit}</strong></div>
      <div><span>ID</span><strong>${followUp.id}</strong></div>
    </div>
  </div>
`;

demandContainer.innerHTML = demands.map(renderDemand).join("");
followUpContainer.innerHTML = followUps.map(renderFollowUp).join("");
