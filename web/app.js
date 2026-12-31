(() => {
  const IST_ZONE = "Asia/Kolkata";
  const STORAGE_KEY = "dear_pilya_web_state_v1";

  const GREETING_CARDS = [
    {
      id: "card_thick_and_thin",
      title: "Through Thick & Thin",
      subtitle: "My safest corner in the whole world",
      salutation: "Dearest Pilya,",
      body: "Thank you for being my best friend through thick and thin. On the loud, happy days you laugh the brightest with me, and on the quiet, heavy days you make everything feel lighter just by being there. I don't think you even realize how deeply grateful I am for every single moment we've shared.",
      signOff: "Forever grateful for you",
      badgeTag: "CARD I",
      image: "assets/lanterns.jpg",
    },
    {
      id: "card_absolute_world",
      title: "My Absolute World",
      subtitle: "Read whenever you forget how loved you are",
      salutation: "Hey Pilya,",
      body: "I just want to remind you that you mean the absolute world to me. You turn ordinary afternoons into favorite memories and simple conversations into highlights of my week. Never doubt for a single second how important, irreplaceable, and cherished you are in my life.",
      signOff: "You mean everything",
      badgeTag: "CARD II",
      image: "assets/hero.jpg",
    },
    {
      id: "card_best_thing",
      title: "Best Thing of This Year",
      subtitle: "My favorite chapter by far",
      salutation: "Sweet Pilya,",
      body: "Thank you for coming into my life this year. Out of every surprise, twist, and memory this year brought, meeting and knowing you has easily been the very best thing that happened to me. Starting the new year with you as my best friend is the greatest gift I could ever ask for.",
      signOff: "My favorite plot twist",
      badgeTag: "CARD III",
      image: "assets/fireworks.jpg",
    },
    {
      id: "card_little_huge_heart",
      title: "Tiny Height, Huge Heart",
      subtitle: "A very scientific love note for Pilya",
      salutation: "My favorite tiny legend, Pilya,",
      body: "Okay, let's be honest for a second — you might be short in height, but your heart is honestly huge enough to light up an entire galaxy. You bring so much warmth, giggles, and pure joy into my life. I wouldn't trade my favorite pocket-sized bestie for anyone in the universe!",
      signOff: "Short in height, infinite in heart",
      badgeTag: "CARD IV",
      image: "assets/starlight.jpg",
    },
    {
      id: "card_always_stay",
      title: "No Matter What Happens",
      subtitle: "My promise for every storm & sunshine",
      salutation: "Dear Pilya,",
      body: "Always stay with me in any situation, no matter what it is. Whether life gets messy, confusing, overwhelming, or wonderfully wild, I want us to walk through every single chapter side by side. You never have to carry anything alone — my hand is always here for you.",
      signOff: "Right here beside you",
      badgeTag: "CARD V",
      image: null,
    },
    {
      id: "card_forever_support",
      title: "Forever & Always",
      subtitle: "Cheering loudest in your corner",
      salutation: "To my dearest Pilya,",
      body: "I will always love you forever and I will always support you in every dream you chase. When you win, I'll be clapping the loudest; when you stumble, I'll be the first to lift you back up and remind you how brilliant you are. Here's to this year, the next year, and all the years after.",
      signOff: "Always yours to count on",
      badgeTag: "CARD VI",
      image: null,
    },
  ];

  const JOY_NOTES = [
    ["Why You're Magic", "You have this rare gift of turning a completely normal day into something I smile about all night."],
    ["Official Fact", "Scientists tried to measure Pilya's heart compared to her height and the meter broke immediately."],
    ["My Favorite Gift", "Thank you for walking into my life this year — you really are the best thing that happened to me."],
    ["Always Here", "No matter what situation shows up next year, you will always have me on your side."],
    ["Pure Joy", "Your laugh is honestly the fastest cure for any bad mood I have ever had."],
    ["My Promise", "I will always love you forever and support every single dream in that giant heart of yours."],
    ["Bestie Truth", "Through thick and thin, highs and lows, there is nobody I'd rather call my best friend than you, Pilya."],
    ["Gentle Reminder", "Drink some water, take a deep breath, and remember that you mean the absolute world to me."],
    ["Tiny Superpower", "Short enough to need the top shelf, strong enough to carry everyone's smiles effortlessly."],
    ["Midnight Wish", "Every firework this New Year is basically a tiny celebration that I get to have Pilya in my life."],
  ];

  const PROMISES = [
    ["PROMISE 01", "Stay by your side in every situation", "Good days, confusing days, or midnight overthinking — no matter what it is, I'm not going anywhere."],
    ["PROMISE 02", "Support every dream you chase", "I'll be in the front row cheering for every small step and every huge victory ahead of you."],
    ["PROMISE 03", "Love you forever, endlessly", "Seasons change and calendars flip, but how much you mean to me only grows stronger."],
    ["PROMISE 04", "Celebrate every laugh through thick & thin", "More inside jokes, silly photos, spontaneous snacks, and memories that make us smile forever."],
    ["PROMISE 05", "Remind you how huge your heart is", "Even if I tease you about being short, I'll never stop admiring the kindness and joy inside you."],
  ];

  const FULL_LETTER = [
    "Happy New Year, my dearest Pilya!",
    "As this year wraps up and a brand new one begins, I wanted to give you something more special than just a midnight text — a little corner made only for you, so you can always come back and remember how deeply you are loved.",
    "Thank you for coming into my life this year. Truly, you are the best thing that happened to me. Thank you for being my best friend through thick and thin — for listening when my heart was heavy, laughing until we couldn't breathe, and bringing so much warmth and joy into my ordinary days.",
    "I know I love teasing you about being short in height, but the truth is your heart is bigger than anyone's I know. You make everyone around you feel seen, lucky, and happier just by being yourself. You mean the absolute world to me.",
    "So here is my New Year promise to you: please always stay with me in any situation, no matter what it is. I will always love you forever, and I will always support you through every dream, every challenge, and every new chapter waiting ahead.",
    "Here's to us, to our unbreakable bond, and to a bright, magical new year ahead of you, Pilya.",
  ];

  function getIstParts(epochMs) {
    const fmt = new Intl.DateTimeFormat("en-GB", {
      timeZone: IST_ZONE,
      year: "numeric",
      month: "2-digit",
      day: "2-digit",
      hour: "2-digit",
      minute: "2-digit",
      second: "2-digit",
      hour12: false,
    });
    const parts = {};
    fmt.formatToParts(new Date(epochMs)).forEach((p) => { parts[p.type] = p.value; });
    return {
      year: Number(parts.year),
      month: Number(parts.month),
      day: Number(parts.day),
    };
  }

  function nextNewYearIstInfo() {
    const istNow = getIstParts(Date.now());
    const nextYear = istNow.year + 1;
    const targetMs = Date.parse(`${nextYear}-01-01T00:00:00+05:30`);
    return { nextYear, targetMs };
  }

  function formatIstClock(ms) {
    return new Intl.DateTimeFormat("en-US", {
      timeZone: IST_ZONE,
      hour: "numeric",
      minute: "2-digit",
      second: "2-digit",
      hour12: true,
    }).format(new Date(ms)) + " IST";
  }

  function formatIstDateTime(ms) {
    return new Intl.DateTimeFormat("en-US", {
      timeZone: IST_ZONE,
      weekday: "short",
      month: "short",
      day: "numeric",
      year: "numeric",
      hour: "numeric",
      minute: "2-digit",
      hour12: true,
    }).format(new Date(ms)) + " IST";
  }

  function defaultState() {
    const { nextYear } = nextNewYearIstInfo();
    const checkInMs = Date.now() + 45 * 86400_000;
    return {
      openedCards: [],
      favoriteCards: [],
      hugCount: 0,
      letterUnsealed: false,
      customTimers: [],
      builtInCheckInMs: checkInMs,
      wishes: [
        { id: "w1", text: "Make ten brand-new unforgettable memories together", done: false },
        { id: "w2", text: "Stay together through every high and low of the new year", done: false },
        { id: "w3", text: "Celebrate every single win Pilya achieves with treats", done: false },
      ],
      _yearLabel: nextYear,
    };
  }

  function loadState() {
    try {
      const raw = localStorage.getItem(STORAGE_KEY);
      if (!raw) return defaultState();
      return { ...defaultState(), ...JSON.parse(raw) };
    } catch {
      return defaultState();
    }
  }

  const state = loadState();
  const flippedSet = new Set();
  let activeFilter = "all";
  let selectedMood = "rose";
  let lastJoyIdx = -1;

  function saveState() {
    try {
      localStorage.setItem(STORAGE_KEY, JSON.stringify(state));
    } catch { /* ignore storage quota */ }
  }

  function el(tag, className, text) {
    const node = document.createElement(tag);
    if (className) node.className = className;
    if (text !== undefined) node.textContent = text;
    return node;
  }

  function showToast(message) {
    const t = document.getElementById("toast");
    t.textContent = message;
    t.classList.add("show");
    clearTimeout(showToast._timer);
    showToast._timer = setTimeout(() => t.classList.remove("show"), 2400);
  }

  function moodColor(mood) {
    return ({
      gold: "#C88A4B",
      rose: "#C44D73",
      lavender: "#7B67A8",
      amber: "#D98A52",
    })[mood] || "#C44D73";
  }

  // Navigation
  function switchTab(tabName) {
    document.querySelectorAll(".tab-panel").forEach((p) => {
      p.classList.toggle("active", p.id === `tab-${tabName}`);
    });
    document.querySelectorAll("[data-tab]").forEach((b) => {
      b.classList.toggle("active", b.dataset.tab === tabName);
    });
    window.scrollTo({ top: 0, behavior: "smooth" });
  }

  document.querySelectorAll("[data-tab]").forEach((btn) => {
    btn.addEventListener("click", () => switchTab(btn.dataset.tab));
  });
  document.getElementById("openCardsTeaser").addEventListener("click", () => switchTab("cards"));

  // Countdown tick (IST)
  const { nextYear, targetMs: newYearTargetMs } = nextNewYearIstInfo();
  document.getElementById("wishesHeading").textContent = `Our Wishes for ${nextYear}`;
  document.getElementById("celebrationEyebrow").textContent = `${nextYear} CHEERS`;

  function pad2(n) { return String(n).padStart(2, "0"); }

  function calcRemaining(targetMs, nowMs) {
    const diff = targetMs - nowMs;
    if (diff <= 0) return { days: 0, hours: 0, minutes: 0, seconds: 0, reached: true };
    const total = Math.floor(diff / 1000);
    return {
      days: Math.floor(total / 86400),
      hours: Math.floor((total % 86400) / 3600),
      minutes: Math.floor((total % 3600) / 60),
      seconds: total % 60,
      reached: false,
    };
  }

  function renderTimers() {
    const now = Date.now();
    document.getElementById("istClock").textContent = `India Time • ${formatIstClock(now)}`;
    const primary = calcRemaining(newYearTargetMs, now);
    const label = document.getElementById("primaryCountdownLabel");
    const grid = document.getElementById("primaryCountdownGrid");
    const arrived = document.getElementById("primaryArrivedMsg");

    if (primary.reached) {
      label.textContent = `IT'S ${nextYear}, PILYA!`;
      grid.hidden = true;
      arrived.hidden = false;
    } else {
      label.textContent = `UNTIL ${nextYear} BEGINS`;
      grid.hidden = false;
      arrived.hidden = true;
      const showDays = primary.days > 0;
      document.getElementById("primaryDaysWrap").hidden = !showDays;
      grid.classList.toggle("has-days", showDays);
      document.getElementById("primaryDays").textContent = pad2(primary.days);
      document.getElementById("primaryHours").textContent = pad2(primary.hours);
      document.getElementById("primaryMinutes").textContent = pad2(primary.minutes);
      document.getElementById("primarySeconds").textContent = pad2(primary.seconds);
    }

    const list = document.getElementById("customTimersList");
    const builtIn = [
      {
        id: "builtin_stargazing",
        title: `${nextYear} Memory Check-In`,
        note: "A reminder to pause, look at the stars, and appreciate how far we've come.",
        targetMs: state.builtInCheckInMs,
        mood: "lavender",
        isBuiltIn: true,
      },
    ];
    const items = [...state.customTimers, ...builtIn];
    list.innerHTML = "";
    items.forEach((item) => {
      const rem = calcRemaining(item.targetMs, now);
      const color = moodColor(item.mood);
      const card = el("article", "card");
      card.style.borderColor = `${color}47`;

      const head = el("div", "timer-card-head");
      const meta = el("div");
      meta.appendChild(el("h3", "", item.title));
      const dt = el("div", "timer-date", formatIstDateTime(item.targetMs));
      dt.style.color = color;
      meta.appendChild(dt);
      head.appendChild(meta);

      if (!item.isBuiltIn) {
        const del = el("button", "icon-btn", "🗑");
        del.type = "button";
        del.setAttribute("aria-label", "Delete countdown");
        del.addEventListener("click", () => {
          state.customTimers = state.customTimers.filter((t) => t.id !== item.id);
          saveState();
          renderTimers();
        });
        head.appendChild(del);
      }
      card.appendChild(head);

      if (item.note) card.appendChild(el("p", "timer-note", item.note));

      if (rem.reached) {
        const done = el("button", "btn-outline full-width", "🎉 Moment is here! Celebrate");
        done.style.marginTop = "12px";
        done.type = "button";
        done.addEventListener("click", openCelebration);
        card.appendChild(done);
      } else {
        const mGrid = el("div", "mini-timer-grid");
        [[rem.days, "D"], [pad2(rem.hours), "H"], [pad2(rem.minutes), "M"], [pad2(rem.seconds), "S"]].forEach(([v, u]) => {
          const unit = el("div", "mini-unit");
          unit.appendChild(el("strong", "", String(v)));
          const s = el("span", "", u);
          s.style.color = color;
          unit.appendChild(s);
          mGrid.appendChild(unit);
        });
        card.appendChild(mGrid);
      }
      list.appendChild(card);
    });
  }

  // Add timer modal
  const addTimerModal = document.getElementById("addTimerModal");
  const dateInput = document.getElementById("timerDateInput");
  const defaultFuture = new Date(Date.now() + 7 * 86400_000);
  dateInput.value = `${defaultFuture.getFullYear()}-${pad2(defaultFuture.getMonth() + 1)}-${pad2(defaultFuture.getDate())}`;

  document.getElementById("openAddTimerBtn").addEventListener("click", () => { addTimerModal.hidden = false; });
  document.getElementById("cancelTimerBtn").addEventListener("click", () => { addTimerModal.hidden = true; });
  addTimerModal.addEventListener("click", (e) => { if (e.target === addTimerModal) addTimerModal.hidden = true; });

  document.querySelectorAll("#moodChips .chip").forEach((chip) => {
    chip.addEventListener("click", () => {
      selectedMood = chip.dataset.mood;
      document.querySelectorAll("#moodChips .chip").forEach((c) => c.classList.toggle("active", c === chip));
    });
  });

  document.getElementById("addTimerForm").addEventListener("submit", (e) => {
    e.preventDefault();
    const title = document.getElementById("timerTitleInput").value.trim();
    const note = document.getElementById("timerNoteInput").value.trim();
    const dateVal = dateInput.value;
    const timeVal = document.getElementById("timerTimeInput").value || "19:00";
    if (!title || !dateVal) return;
    const targetMs = Date.parse(`${dateVal}T${timeVal}:00+05:30`);
    state.customTimers.unshift({
      id: `custom_${Date.now()}`,
      title,
      note,
      targetMs,
      mood: selectedMood,
      isBuiltIn: false,
    });
    saveState();
    e.target.reset();
    dateInput.value = `${defaultFuture.getFullYear()}-${pad2(defaultFuture.getMonth() + 1)}-${pad2(defaultFuture.getDate())}`;
    document.getElementById("timerTimeInput").value = "19:00";
    addTimerModal.hidden = true;
    renderTimers();
    showToast("Countdown saved in IST!");
  });

  // Greeting Cards
  function updateProgressBars() {
    const opened = state.openedCards.length;
    const total = GREETING_CARDS.length;
    const pct = `${Math.round((opened / total) * 100)}%`;
    document.getElementById("teaserProgressText").textContent = `${opened} of ${total} opened with love`;
    document.getElementById("cardsProgressText").textContent = `${opened} of ${total} opened with love`;
    document.getElementById("teaserProgressBar").style.width = pct;
    document.getElementById("cardsProgressBar").style.width = pct;
    const hugEl = document.getElementById("hugCounterText");
    if (state.hugCount > 0) {
      hugEl.hidden = false;
      hugEl.textContent = `${state.hugCount} hugs sent`;
    } else {
      hugEl.hidden = true;
    }
  }

  function renderCards() {
    updateProgressBars();
    const container = document.getElementById("cardsList");
    container.innerHTML = "";
    const filtered = GREETING_CARDS.filter((c) => {
      if (activeFilter === "unopened") return !state.openedCards.includes(c.id);
      if (activeFilter === "favorites") return state.favoriteCards.includes(c.id);
      return true;
    });

    if (filtered.length === 0) {
      const empty = el("div", "card", activeFilter === "favorites"
        ? "Tap the heart on any card to keep your favorite messages here."
        : "You opened every single card! Happy New Year, Pilya.");
      empty.style.textAlign = "center";
      empty.style.color = "var(--soft-mauve)";
      container.appendChild(empty);
      return;
    }

    filtered.forEach((card) => {
      const isOpened = state.openedCards.includes(card.id);
      const isFav = state.favoriteCards.includes(card.id);
      const isFlipped = flippedSet.has(card.id);

      const scene = el("div", "flip-scene");
      const flipEl = el("div", `flip-card${isFlipped ? " is-flipped" : ""}`);

      // Front
      const front = el("div", `flip-face flip-front${card.image ? " has-art" : ""}`);
      if (card.image) {
        const img = el("img");
        img.src = card.image;
        img.alt = card.title;
        front.appendChild(img);
      } else {
        front.appendChild(el("div", "flip-front-foil-burst"));
      }

      const top = el("div", "front-top");
      top.appendChild(el("span", "card-badge", `${card.badgeTag} • ${isOpened ? "OPENED" : "SEALED"}`));
      const favBtn = el("button", "fav-btn", isFav ? "♥" : "♡");
      favBtn.type = "button";
      favBtn.setAttribute("aria-label", isFav ? "Remove favorite" : "Favorite card");
      favBtn.addEventListener("click", (e) => {
        e.stopPropagation();
        toggleFavorite(card.id);
      });
      top.appendChild(favBtn);
      front.appendChild(top);

      const bottom = el("div", "front-bottom");
      bottom.appendChild(el("h3", "", card.title));
      bottom.appendChild(el("p", "", card.subtitle));
      bottom.appendChild(el("span", "tap-hint", "Tap to open →"));
      front.appendChild(bottom);

      // Back
      const back = el("div", "flip-face flip-back");
      const bHead = el("div", "flip-back-head");
      bHead.appendChild(el("span", "", `✨ ${card.badgeTag}`));
      const favBtn2 = el("button", "fav-btn", isFav ? "♥" : "♡");
      favBtn2.type = "button";
      favBtn2.addEventListener("click", (e) => {
        e.stopPropagation();
        toggleFavorite(card.id);
      });
      bHead.appendChild(favBtn2);
      back.appendChild(bHead);

      const content = el("div");
      content.appendChild(el("div", "letter-salutation", card.salutation));
      content.appendChild(el("p", "letter-body", card.body));
      content.appendChild(el("div", "letter-signoff", `— ${card.signOff}`));
      back.appendChild(content);

      const actions = el("div", "back-actions");
      const hugBtn = el("button", "btn-primary", "🤗 Send a Hug");
      hugBtn.type = "button";
      hugBtn.addEventListener("click", (e) => {
        e.stopPropagation();
        state.hugCount += 1;
        saveState();
        updateProgressBars();
        launchBurst();
        showToast("Huge warm hug sent to Pilya!");
      });
      const shareBtn = el("button", "btn-outline", "Share");
      shareBtn.type = "button";
      shareBtn.addEventListener("click", async (e) => {
        e.stopPropagation();
        const text = `${card.salutation}\n\n${card.body}\n\n— ${card.signOff}`;
        if (navigator.share) {
          try { await navigator.share({ title: card.title, text }); return; } catch { /* fallback */ }
        }
        try {
          await navigator.clipboard.writeText(text);
          showToast("Card message copied to clipboard!");
        } catch {
          showToast("Could not copy automatically");
        }
      });
      actions.append(hugBtn, shareBtn);
      back.appendChild(actions);
      back.appendChild(el("p", "flip-back-hint", "Tap card to flip back"));

      flipEl.addEventListener("click", () => {
        if (flippedSet.has(card.id)) {
          flippedSet.delete(card.id);
          flipEl.classList.remove("is-flipped");
        } else {
          flippedSet.add(card.id);
          flipEl.classList.add("is-flipped");
          if (!state.openedCards.includes(card.id)) {
            state.openedCards.push(card.id);
            saveState();
            updateProgressBars();
            front.querySelector(".card-badge").textContent = `${card.badgeTag} • OPENED`;
          }
        }
      });

      flipEl.append(front, back);
      scene.appendChild(flipEl);
      container.appendChild(scene);
    });
  }

  function toggleFavorite(id) {
    if (state.favoriteCards.includes(id)) {
      state.favoriteCards = state.favoriteCards.filter((x) => x !== id);
    } else {
      state.favoriteCards.push(id);
    }
    saveState();
    renderCards();
  }

  document.querySelectorAll("#cardFilters .chip").forEach((chip) => {
    chip.addEventListener("click", () => {
      activeFilter = chip.dataset.filter;
      document.querySelectorAll("#cardFilters .chip").forEach((c) => c.classList.toggle("active", c === chip));
      renderCards();
    });
  });

  // Joy Jar & Promises
  function pickJoyNote() {
    let idx = Math.floor(Math.random() * JOY_NOTES.length);
    if (idx === lastJoyIdx) idx = (idx + 1) % JOY_NOTES.length;
    lastJoyIdx = idx;
    const [label, message] = JOY_NOTES[idx];
    const display = document.getElementById("joyNoteDisplay");
    display.className = "joy-note-card";
    display.innerHTML = "";
    display.appendChild(el("div", "joy-note-label", label));
    display.appendChild(el("p", "joy-note-text", message));
    document.getElementById("pickJoyNoteBtn").textContent = "✨ Pick Another Note";
    launchBurst();
  }

  document.getElementById("joyJarBtn").addEventListener("click", pickJoyNote);
  document.getElementById("pickJoyNoteBtn").addEventListener("click", pickJoyNote);

  document.getElementById("heartMeterCard").addEventListener("click", () => {
    const hBar = document.getElementById("heartBar");
    const jBar = document.getElementById("joyBar");
    hBar.style.width = "22%";
    jBar.style.width = "22%";
    setTimeout(() => {
      hBar.style.width = "100%";
      jBar.style.width = "100%";
      launchBurst();
    }, 180);
  });

  function renderPromises() {
    const container = document.getElementById("promisesList");
    container.innerHTML = "";
    PROMISES.forEach(([tag, title, desc]) => {
      const card = el("article", "card promise-card");
      card.appendChild(el("div", "promise-icon", "✓"));
      const body = el("div");
      body.appendChild(el("div", "promise-tag", tag));
      body.appendChild(el("h3", "", title));
      body.appendChild(el("p", "", desc));
      card.appendChild(body);
      container.appendChild(card);
    });
  }

  // Letter & Wishes
  function renderLetter() {
    const container = document.getElementById("letterContainer");
    container.innerHTML = "";
    if (!state.letterUnsealed) {
      const env = el("div", "envelope-card");
      env.appendChild(el("div", "envelope-eyebrow", "FOR MY BESTIE"));
      env.appendChild(el("div", "envelope-name", "Pilya"));
      env.appendChild(el("div", "wax-seal", "♥"));
      env.appendChild(el("h3", "", "Break Seal to Read"));
      env.appendChild(el("p", "muted-sub", "Tap the seal to open your letter"));
      env.addEventListener("click", () => {
        state.letterUnsealed = true;
        saveState();
        launchBurst();
        renderLetter();
      });
      container.appendChild(env);
    } else {
      const sheet = el("article", "stationery-card");
      sheet.appendChild(el("div", "letter-salutation", "My Dearest Pilya,"));
      FULL_LETTER.forEach((p) => sheet.appendChild(el("p", "", p)));
      sheet.appendChild(el("div", "letter-signoff", "♥ Always loving you & cheering for you,"));
      const sig = el("div", "letter-salutation", "Your Best Friend Forever");
      sig.style.marginTop = "-10px";
      sheet.appendChild(sig);
      container.appendChild(sheet);
    }
  }

  function renderWishes() {
    const list = document.getElementById("wishesList");
    list.innerHTML = "";
    if (state.wishes.length === 0) {
      const empty = el("div", "card", "Add your first wish for the new year above.");
      empty.style.textAlign = "center";
      empty.style.color = "var(--soft-mauve)";
      list.appendChild(empty);
      return;
    }
    state.wishes.forEach((wish) => {
      const row = el("div", `wish-item${wish.done ? " done" : ""}`);
      const check = el("button", "icon-btn", wish.done ? "✔" : "○");
      check.style.color = wish.done ? "var(--berry-rose)" : "var(--blush-accent)";
      check.type = "button";
      check.addEventListener("click", () => {
        wish.done = !wish.done;
        saveState();
        renderWishes();
      });
      const txt = el("span", "wish-text", wish.text);
      txt.addEventListener("click", () => {
        wish.done = !wish.done;
        saveState();
        renderWishes();
      });
      const del = el("button", "icon-btn", "🗑");
      del.type = "button";
      del.setAttribute("aria-label", "Delete wish");
      del.addEventListener("click", () => {
        state.wishes = state.wishes.filter((w) => w.id !== wish.id);
        saveState();
        renderWishes();
      });
      row.append(check, txt, del);
      list.appendChild(row);
    });
  }

  document.getElementById("wishForm").addEventListener("submit", (e) => {
    e.preventDefault();
    const input = document.getElementById("wishInput");
    const text = input.value.trim();
    if (!text) return;
    state.wishes.unshift({ id: `w_${Date.now()}`, text, done: false });
    saveState();
    input.value = "";
    launchBurst();
    renderWishes();
  });

  document.getElementById("sparklerModeBtn").addEventListener("click", launchBurst);

  // Ambient Floating Hearts & Gold Sparkles
  const ambCanvas = document.getElementById("ambientCanvas");
  const ambCtx = ambCanvas.getContext("2d");
  const seeds = Array.from({ length: 28 }, (_, i) => ({
    x: Math.random(),
    y: Math.random(),
    r: 3 + Math.random() * 4.5,
    phase: Math.random() * Math.PI * 2,
    kind: i % 3,
  }));

  function resizeCanvas(c) {
    const dpr = Math.min(window.devicePixelRatio || 1, 2);
    c.width = window.innerWidth * dpr;
    c.height = window.innerHeight * dpr;
    const ctx = c.getContext("2d");
    ctx.setTransform(dpr, 0, 0, dpr, 0, 0);
  }

  function drawHeart(ctx, x, y, r, color) {
    ctx.beginPath();
    ctx.moveTo(x, y + r * 0.8);
    ctx.bezierCurveTo(x - r * 1.3, y - r * 0.1, x - r * 0.65, y - r * 1.2, x, y - r * 0.4);
    ctx.bezierCurveTo(x + r * 0.65, y - r * 1.2, x + r * 1.3, y - r * 0.1, x, y + r * 0.8);
    ctx.closePath();
    ctx.fillStyle = color;
    ctx.fill();
  }

  function animateAmbient(ts) {
    const t = ts * 0.001;
    const w = window.innerWidth;
    const h = window.innerHeight;
    ambCtx.clearRect(0, 0, w, h);
    seeds.forEach((s) => {
      const a = 0.14 + 0.3 * ((Math.sin(t + s.phase) + 1) / 2);
      const x = s.x * w + Math.sin(t * 0.8 + s.phase) * 10;
      const y = s.y * h + Math.cos(t * 0.5 + s.phase) * 8;
      if (s.kind === 0) {
        drawHeart(ambCtx, x, y, s.r, `rgba(229,122,155,${(a * 0.72).toFixed(3)})`);
      } else if (s.kind === 1) {
        ambCtx.beginPath();
        ambCtx.arc(x, y, s.r * 1.4, 0, Math.PI * 2);
        ambCtx.fillStyle = `rgba(232,184,109,${(a * 0.45).toFixed(3)})`;
        ambCtx.fill();
      } else {
        ambCtx.beginPath();
        ambCtx.arc(x, y, s.r, 0, Math.PI * 2);
        ambCtx.fillStyle = `rgba(123,103,168,${(a * 0.28).toFixed(3)})`;
        ambCtx.fill();
      }
    });
    requestAnimationFrame(animateAmbient);
  }

  // Burst Overlay
  const burstCanvas = document.getElementById("burstCanvas");
  const burstCtx = burstCanvas.getContext("2d");
  const BURST_COLORS = ["#C44D73", "#E57A9B", "#E8B86D", "#C88A4B", "#7B67A8"];
  let burstParticles = [];
  let burstRunning = false;

  function launchBurst() {
    const ox = window.innerWidth * 0.5;
    const oy = window.innerHeight * 0.42;
    for (let i = 0; i < 34; i++) {
      const angle = (i / 34) * Math.PI * 2 + (Math.random() - 0.5) * 0.25;
      burstParticles.push({
        x: ox,
        y: oy,
        vx: Math.cos(angle) * (4 + Math.random() * 6),
        vy: Math.sin(angle) * (4 + Math.random() * 6) - 2,
        r: 4 + Math.random() * 5,
        color: BURST_COLORS[i % BURST_COLORS.length],
        life: 1,
        isHeart: i % 3 === 0,
      });
    }
    if (!burstRunning) {
      burstRunning = true;
      requestAnimationFrame(tickBurst);
    }
  }

  function tickBurst() {
    burstCtx.clearRect(0, 0, window.innerWidth, window.innerHeight);
    burstParticles = burstParticles.filter((p) => p.life > 0.02);
    burstParticles.forEach((p) => {
      p.x += p.vx;
      p.y += p.vy;
      p.vy += 0.14;
      p.life -= 0.018;
      burstCtx.globalAlpha = Math.max(0, p.life);
      if (p.isHeart) {
        drawHeart(burstCtx, p.x, p.y, p.r * 1.4, p.color);
      } else {
        burstCtx.beginPath();
        burstCtx.arc(p.x, p.y, p.r, 0, Math.PI * 2);
        burstCtx.fillStyle = p.color;
        burstCtx.fill();
      }
    });
    burstCtx.globalAlpha = 1;
    if (burstParticles.length > 0) {
      requestAnimationFrame(tickBurst);
    } else {
      burstRunning = false;
    }
  }

  // Celebration Modal Fireworks
  const celebModal = document.getElementById("celebrationModal");
  const fwCanvas = document.getElementById("fireworksCanvas");
  const fwCtx = fwCanvas.getContext("2d");
  let fwParticles = [];
  let fwRunning = false;

  function spawnFireworks() {
    const centers = [[0.25, 0.22], [0.78, 0.25], [0.5, 0.16], [0.22, 0.65], [0.8, 0.62]];
    centers.forEach(([fx, fy]) => {
      const ox = window.innerWidth * fx;
      const oy = window.innerHeight * fy;
      for (let i = 0; i < 20; i++) {
        const angle = (i / 20) * Math.PI * 2 + Math.random() * 0.2;
        const speed = 2.2 + Math.random() * 3.8;
        fwParticles.push({
          x: ox,
          y: oy,
          vx: Math.cos(angle) * speed,
          vy: Math.sin(angle) * speed,
          r: 3.5 + Math.random() * 4.5,
          color: BURST_COLORS[Math.floor(Math.random() * BURST_COLORS.length)],
          life: 1,
          isHeart: i % 4 === 0,
        });
      }
    });
    if (!fwRunning) {
      fwRunning = true;
      requestAnimationFrame(tickFireworks);
    }
  }

  function tickFireworks() {
    fwCtx.clearRect(0, 0, window.innerWidth, window.innerHeight);
    fwParticles = fwParticles.filter((p) => p.life > 0.02);
    fwParticles.forEach((p) => {
      p.x += p.vx;
      p.y += p.vy;
      p.vy += 0.05;
      p.life -= 0.012;
      fwCtx.globalAlpha = Math.max(0, p.life);
      if (p.isHeart) {
        drawHeart(fwCtx, p.x, p.y, p.r * 1.4, p.color);
      } else {
        fwCtx.beginPath();
        fwCtx.arc(p.x, p.y, p.r, 0, Math.PI * 2);
        fwCtx.fillStyle = p.color;
        fwCtx.fill();
      }
    });
    fwCtx.globalAlpha = 1;
    if (fwParticles.length > 0 && !celebModal.hidden) {
      requestAnimationFrame(tickFireworks);
    } else {
      fwRunning = false;
      fwCtx.clearRect(0, 0, window.innerWidth, window.innerHeight);
    }
  }

  function openCelebration() {
    celebModal.hidden = false;
    spawnFireworks();
  }

  function closeCelebration() {
    celebModal.hidden = true;
  }

  document.getElementById("celebrateNowBtn").addEventListener("click", openCelebration);
  document.getElementById("heroSparkleBtn").addEventListener("click", openCelebration);
  document.getElementById("moreSparklesBtn").addEventListener("click", spawnFireworks);
  document.getElementById("celebrationCloseX").addEventListener("click", closeCelebration);
  document.getElementById("celebrationDoneBtn").addEventListener("click", closeCelebration);

  function handleResize() {
    resizeCanvas(ambCanvas);
    resizeCanvas(burstCanvas);
    resizeCanvas(fwCanvas);
  }
  window.addEventListener("resize", handleResize);
  handleResize();
  requestAnimationFrame(animateAmbient);

  // Initial render
  renderTimers();
  setInterval(renderTimers, 1000);
  renderCards();
  renderPromises();
  renderLetter();
  renderWishes();
})();
