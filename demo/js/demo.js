(function () {
  const FALLBACK_IMG =
    "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=1000&q=80";

  function getDestinations() {
    return Array.isArray(window.INAGO_DESTINATIONS)
      ? window.INAGO_DESTINATIONS
      : [];
  }

  function escapeHtml(str) {
    return String(str || "")
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;");
  }

  function setupNavbar() {
    const hamburgerBtn = document.getElementById("hamburgerBtn");
    const navbarMenu = document.getElementById("navbarMenu");
    if (hamburgerBtn && navbarMenu) {
      hamburgerBtn.addEventListener("click", function () {
        navbarMenu.classList.toggle("active");
      });
      navbarMenu.querySelectorAll("a").forEach((link) => {
        link.addEventListener("click", () =>
          navbarMenu.classList.remove("active")
        );
      });
    }

    // Search Modal
    const searchBtn = document.querySelector(".search-btn");
    const searchModal = document.getElementById("searchModal");
    const closeSearch = document.getElementById("closeSearchModal");
    const modalInput = document.getElementById("modalSearchInput");
    const modalResults = document.getElementById("modalSearchResults");

    if (searchBtn && searchModal) {
      searchBtn.addEventListener("click", () => {
        searchModal.classList.add("open");
        if (modalInput) {
          modalInput.value = "";
          renderModalResults("");
          setTimeout(() => modalInput.focus(), 50);
        }
      });
      if (closeSearch) {
        closeSearch.addEventListener("click", () =>
          searchModal.classList.remove("open")
        );
      }
      searchModal.addEventListener("click", (e) => {
        if (e.target === searchModal) searchModal.classList.remove("open");
      });
      if (modalInput) {
        modalInput.addEventListener("input", () =>
          renderModalResults(modalInput.value)
        );
      }
    }

    function renderModalResults(query) {
      if (!modalResults) return;
      const q = query.trim().toLowerCase();
      const list = getDestinations()
        .filter(
          (d) =>
            !q ||
            d.nama.toLowerCase().includes(q) ||
            d.daerah.toLowerCase().includes(q) ||
            d.kategori.toLowerCase().includes(q)
        )
        .slice(0, 8);

      if (list.length === 0) {
        modalResults.innerHTML =
          '<p style="color:#666;padding:1rem 0;">Destinasi tidak ditemukan.</p>';
        return;
      }

      modalResults.innerHTML = list
        .map(
          (d) => `
          <a href="detail.html?id=${d.id}" class="modal-result-item">
            <img src="${escapeHtml(d.imagePath)}" alt="${escapeHtml(d.nama)}" onerror="this.src='${FALLBACK_IMG}'" />
            <div>
              <strong>${escapeHtml(d.nama)}</strong>
              <span>${escapeHtml(d.daerah)} • ${escapeHtml(d.kategori)} • ★ ${d.rating}</span>
            </div>
          </a>`
        )
        .join("");
    }
  }

  function renderLanding() {
    const destGrid = document.getElementById("destinationsGrid");
    const popularCarousel = document.getElementById("popularCarousel");
    if (!destGrid && !popularCarousel) return;

    const all = getDestinations();
    const statDest = document.getElementById("statDestCount");
    const statReview = document.getElementById("statReviewCount");
    if (statDest) statDest.textContent = all.length + "+";
    if (statReview) {
      const totalRev = all.reduce((acc, d) => acc + (d.jumlahReview || 0), 0);
      statReview.textContent =
        totalRev > 1000
          ? (totalRev / 1000).toFixed(1).replace(/\.0$/, "") + "K+"
          : String(totalRev);
    }

    // Pick featured destinations across regions (up to 8 cards for clean 4-column grid)
    if (destGrid) {
      const regions = ["Banyumas", "Cilacap", "Kebumen", "Purbalingga"];
      const featured = [];
      regions.forEach((reg) => {
        const matches = all.filter((d) => d.daerah === reg).slice(0, 2);
        featured.push(...matches);
      });

      destGrid.innerHTML = featured
        .map(
          (d) => `
          <article class="destination-card" id="${escapeHtml(d.daerah.toLowerCase())}" onclick="window.location.href='detail.html?id=${d.id}'" style="cursor:pointer;">
            <img src="${escapeHtml(d.imagePath)}" alt="${escapeHtml(d.nama)}" title="${escapeHtml(d.nama)}" class="card-image" loading="lazy" onerror="this.src='${FALLBACK_IMG}'" />
            <div class="card-overlay">
              <div class="card-content">
                <span class="demo-region-badge">${escapeHtml(d.daerah)}</span>
                <h3>${escapeHtml(d.nama)}</h3>
                <p class="card-label">${escapeHtml(d.kategori)} • ${escapeHtml(d.hargaTiket)}</p>
              </div>
              <button class="card-arrow-btn" type="button" onclick="event.stopPropagation(); window.location.href='detail.html?id=${d.id}'" title="Lihat detail ${escapeHtml(d.nama)}" aria-label="Lihat detail destinasi">
                <i class="fas fa-arrow-right"></i>
              </button>
            </div>
          </article>`
        )
        .join("");
    }

    if (popularCarousel) {
      const top = [...all]
        .sort((a, b) => b.rating - a.rating)
        .slice(0, 8);

      popularCarousel.innerHTML = top
        .map(
          (d) => `
          <article class="popular-card" onclick="window.location.href='detail.html?id=${d.id}'" style="cursor:pointer;">
            <img src="${escapeHtml(d.imagePath)}" alt="${escapeHtml(d.nama)}" title="${escapeHtml(d.nama)}" class="popular-image" loading="lazy" onerror="this.src='${FALLBACK_IMG}'" />
            <div class="popular-card-caption">
              <strong>${escapeHtml(d.nama)}</strong>
              <span>${escapeHtml(d.daerah)} • ★ ${d.rating}</span>
            </div>
            <button class="bookmark-btn" type="button" aria-label="Bookmark" onclick="event.stopPropagation(); this.classList.toggle('saved');">
              <i class="fas fa-bookmark"></i>
            </button>
          </article>`
        )
        .join("");

      popularCarousel.addEventListener("wheel", function (e) {
        if (Math.abs(e.deltaY) > Math.abs(e.deltaX)) {
          e.preventDefault();
          popularCarousel.scrollLeft += e.deltaY;
        }
      });
    }
  }

  function renderExplore() {
    const grid = document.getElementById("exploreGrid");
    if (!grid) return;

    const params = new URLSearchParams(window.location.search);
    let activeRegion = params.get("daerah") || "Semua";
    let activeCategory = "Semua";
    let sortBy = "rating";
    let searchQuery = params.get("q") || "";

    const searchInput = document.getElementById("exploreSearch");
    const regionSelect = document.getElementById("regionFilter");
    const categorySelect = document.getElementById("categoryFilter");
    const sortSelect = document.getElementById("sortFilter");
    const countEl = document.getElementById("exploreCount");

    if (searchInput) searchInput.value = searchQuery;
    if (regionSelect) regionSelect.value = activeRegion;

    function update() {
      const all = getDestinations();
      const q = (searchInput ? searchInput.value : "").trim().toLowerCase();
      const reg = regionSelect ? regionSelect.value : activeRegion;
      const cat = categorySelect ? categorySelect.value : activeCategory;
      const sort = sortSelect ? sortSelect.value : sortBy;

      let filtered = all.filter((d) => {
        const matchQ =
          !q ||
          d.nama.toLowerCase().includes(q) ||
          d.deskripsi.toLowerCase().includes(q) ||
          d.daerah.toLowerCase().includes(q);
        const matchReg = reg === "Semua" || d.daerah === reg;
        const matchCat = cat === "Semua" || d.kategori === cat;
        return matchQ && matchReg && matchCat;
      });

      if (sort === "rating") {
        filtered.sort((a, b) => b.rating - a.rating);
      } else {
        filtered.sort((a, b) => a.nama.localeCompare(b.nama));
      }

      if (countEl) {
        countEl.textContent = `Menampilkan ${filtered.length} destinasi`;
      }

      if (filtered.length === 0) {
        grid.innerHTML =
          '<div style="grid-column:1/-1;text-align:center;padding:3rem;color:#666;">Tidak ada destinasi yang sesuai dengan filter.</div>';
        return;
      }

      grid.innerHTML = filtered
        .map(
          (d) => `
          <article class="explore-card" onclick="window.location.href='detail.html?id=${d.id}'">
            <div class="explore-card-img-wrap">
              <img src="${escapeHtml(d.imagePath)}" alt="${escapeHtml(d.nama)}" loading="lazy" onerror="this.src='${FALLBACK_IMG}'" />
              <span class="explore-badge">${escapeHtml(d.kategori)}</span>
              <span class="explore-rating"><i class="fas fa-star"></i> ${d.rating}</span>
            </div>
            <div class="explore-card-body">
              <div class="explore-region"><i class="fas fa-location-dot"></i> ${escapeHtml(d.daerah)}</div>
              <h3>${escapeHtml(d.nama)}</h3>
              <p>${escapeHtml(d.deskripsi.slice(0, 110))}...</p>
              <div class="explore-card-footer">
                <span class="explore-price">${escapeHtml(d.hargaTiket)}</span>
                <span class="explore-hours"><i class="far fa-clock"></i> ${escapeHtml(d.jamBuka)} - ${escapeHtml(d.jamTutup)}</span>
              </div>
            </div>
          </article>`
        )
        .join("");
    }

    [searchInput, regionSelect, categorySelect, sortSelect].forEach((el) => {
      if (el) el.addEventListener("input", update);
      if (el) el.addEventListener("change", update);
    });

    update();
  }

  function renderDetail() {
    const container = document.getElementById("detailContainer");
    if (!container) return;

    const params = new URLSearchParams(window.location.search);
    const id = Number(params.get("id")) || 1;
    const all = getDestinations();
    const d = all.find((item) => item.id === id) || all[0];
    if (!d) return;

    document.title = `${d.nama} — InaGo`;

    const related = all
      .filter((item) => item.id !== d.id && item.daerah === d.daerah)
      .slice(0, 3);

    container.innerHTML = `
      <div class="detail-breadcrumb">
        <a href="index.html">Home</a> /
        <a href="explore.html?daerah=${encodeURIComponent(d.daerah)}">${escapeHtml(d.daerah)}</a> /
        <span>${escapeHtml(d.nama)}</span>
      </div>
      <div class="detail-hero-card">
        <img src="${escapeHtml(d.imagePath)}" alt="${escapeHtml(d.nama)}" class="detail-main-img" onerror="this.src='${FALLBACK_IMG}'" />
        <div class="detail-header-info">
          <div class="detail-badges">
            <span class="detail-cat-badge">${escapeHtml(d.kategori)}</span>
            <span class="detail-loc-badge"><i class="fas fa-map-marker-alt"></i> ${escapeHtml(d.daerah)}, Jawa Tengah</span>
          </div>
          <h1>${escapeHtml(d.nama)}</h1>
          <div class="detail-meta-grid">
            <div class="detail-meta-box">
              <i class="fas fa-ticket-alt"></i>
              <div><small>Harga Tiket</small><strong>${escapeHtml(d.hargaTiket)}</strong></div>
            </div>
            <div class="detail-meta-box">
              <i class="fas fa-clock"></i>
              <div><small>Jam Operasional</small><strong>${escapeHtml(d.jamBuka)} - ${escapeHtml(d.jamTutup)}</strong></div>
            </div>
            <div class="detail-meta-box">
              <i class="fas fa-star"></i>
              <div><small>Rating & Ulasan</small><strong>${d.rating} / 5.0 (${d.jumlahReview} ulasan)</strong></div>
            </div>
            <div class="detail-meta-box">
              <i class="fas fa-phone"></i>
              <div><small>Kontak</small><strong>${escapeHtml(d.kontak)}</strong></div>
            </div>
          </div>
          <div class="detail-section">
            <h3>Tentang Destinasi</h3>
            <p>${escapeHtml(d.deskripsi)}</p>
          </div>
          <div class="detail-section">
            <h3>Fasilitas</h3>
            <p>${escapeHtml(d.fasilitas)}</p>
          </div>
        </div>
      </div>

      <div class="detail-related">
        <h3>Rekomendasi Lainnya di ${escapeHtml(d.daerah)}</h3>
        <div class="explore-grid">
          ${related
            .map(
              (r) => `
              <article class="explore-card" onclick="window.location.href='detail.html?id=${r.id}'">
                <div class="explore-card-img-wrap">
                  <img src="${escapeHtml(r.imagePath)}" alt="${escapeHtml(r.nama)}" loading="lazy" onerror="this.src='${FALLBACK_IMG}'" />
                  <span class="explore-badge">${escapeHtml(r.kategori)}</span>
                  <span class="explore-rating"><i class="fas fa-star"></i> ${r.rating}</span>
                </div>
                <div class="explore-card-body">
                  <h3>${escapeHtml(r.nama)}</h3>
                  <p>${escapeHtml(r.deskripsi.slice(0, 90))}...</p>
                </div>
              </article>`
            )
            .join("")}
        </div>
      </div>
    `;
  }

  window.scrollToDestinations = function () {
    const el = document.getElementById("destinations");
    if (el) el.scrollIntoView({ behavior: "smooth", block: "start" });
  };

  document.addEventListener("DOMContentLoaded", function () {
    setupNavbar();
    renderLanding();
    renderExplore();
    renderDetail();
  });
})();
