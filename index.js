const playBtn = document.querySelector("button");
const resultText = document.querySelector(".result");
const container2 = document.querySelector(".container2");
const playerChoices = document.querySelectorAll(".container2 .choice");
const playerScoreEl = document.getElementById("player-score");
const computerScoreEl = document.getElementById("computer-score");

const displayImages = document.querySelectorAll(".container1 img");
const playerDisplayImg = displayImages[0];
const computerDisplayImg = displayImages[1];

const options = ["paper", "rock", "scissors"];
let isGameActive = false;
let playerScore = 0;
let computerScore = 0;

playBtn.addEventListener("click", () => {
  isGameActive = true;
  container2.classList.add("active");
  resultText.className = "result";
  resultText.textContent = "Choose your move below!";
  playBtn.textContent = "Playing...";
});

playerChoices.forEach((choice) => {
  choice.addEventListener("click", () => {
    if (!isGameActive) {
      return;
    }

    const playerMove = choice.querySelector("img").alt.toLowerCase();
    const randomIndex = Math.floor(Math.random() * options.length);
    const computerMove = options[randomIndex];

    playerDisplayImg.src = `images/${playerMove}.png`;
    playerDisplayImg.alt = playerMove;

    computerDisplayImg.src = `images/${computerMove}.png`;
    computerDisplayImg.alt = computerMove;

    const outcome = getWinner(playerMove, computerMove);
    resultText.textContent = outcome.message;
    resultText.className = `result ${outcome.status}`;

    if (outcome.status === "win") {
      playerScore++;
      playerScoreEl.textContent = playerScore;
    } else if (outcome.status === "lose") {
      computerScore++;
      computerScoreEl.textContent = computerScore;
    }

    isGameActive = false;
    container2.classList.remove("active");
    playBtn.textContent = "Play Again";
  });
});

function getWinner(player, computer) {
  if (player === computer) {
    return { message: "It's a Draw!", status: "draw" };
  }

  if (
    (player === "rock" && computer === "scissors") ||
    (player === "paper" && computer === "rock") ||
    (player === "scissors" && computer === "paper")
  ) {
    return { message: "Player Wins!", status: "win" };
  } else {
    return { message: "Computer Wins!", status: "lose" };
  }
}
