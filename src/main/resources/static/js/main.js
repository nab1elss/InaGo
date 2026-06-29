document.addEventListener('DOMContentLoaded', function() {
  // Hamburger menu toggle
  const hamburgerBtn = document.getElementById('hamburgerBtn');
  const navbarMenu = document.querySelector('.navbar-menu');
  
  if (hamburgerBtn) {
    hamburgerBtn.addEventListener('click', function() {
      navbarMenu.classList.toggle('active');
    });
  }
  
  // Close menu when link clicked
  document.querySelectorAll('.navbar-menu a').forEach(link => {
    link.addEventListener('click', function() {
      if(navbarMenu.classList.contains('active')) {
          navbarMenu.classList.remove('active');
      }
    });
  });
  
  // Smooth scroll for internal links
  document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function(e) {
      const href = this.getAttribute('href');
      if (href === '#') return;
      
      const target = document.querySelector(href);
      if (target) {
        e.preventDefault();
        target.scrollIntoView({ behavior: 'smooth' });
      }
    });
  });
  
  // Scroll to destinations function
  window.scrollToDestinations = function() {
    const destinationsSection = document.querySelector('.destinations-section');
    if (destinationsSection) {
      destinationsSection.scrollIntoView({ behavior: 'smooth' });
    }
  };
  
  // Navigate to destination detail
  window.navigateToDestination = function(id) {
    window.location.href = '/destinasi/' + id;
  };
  
  // Lazy load images
  if ('IntersectionObserver' in window) {
    const imageObserver = new IntersectionObserver((entries, observer) => {
      entries.forEach(entry => {
        if (entry.isIntersecting) {
          const img = entry.target;
          if (img.dataset.src) {
              img.src = img.dataset.src;
              img.classList.remove('lazy');
              observer.unobserve(img);
          }
        }
      });
    });
    
    document.querySelectorAll('img.lazy').forEach(img => imageObserver.observe(img));
  }
  
  // Navbar active link update on scroll
  window.addEventListener('scroll', function() {
    const navLinks = document.querySelectorAll('.navbar-menu a');
    navLinks.forEach(link => {
      const href = link.getAttribute('href');
      if (href && href.startsWith('#') && href.length > 1) {
          const section = document.querySelector(href);
          if (section && isElementInViewport(section)) {
            // Remove active from all
            navLinks.forEach(l => l.classList.remove('active'));
            link.classList.add('active');
          }
      }
    });
  });
  
  function isElementInViewport(el) {
    const rect = el.getBoundingClientRect();
    return rect.top <= 150 && rect.bottom >= 150;
  }
  
  // Form validation (if there are forms)
  const forms = document.querySelectorAll('form');
  forms.forEach(form => {
    form.addEventListener('submit', function(e) {
      if (!validateForm(form)) {
        e.preventDefault();
      }
    });
  });
});

function validateForm(form) {
  let isValid = true;
  const inputs = form.querySelectorAll('input[required], textarea[required], select[required]');
  
  inputs.forEach(input => {
    if (!input.value.trim()) {
      input.classList.add('error');
      isValid = false;
    } else {
      input.classList.remove('error');
    }
  });
  
  return isValid;
}

// Utility: Show notification/toast
function showNotification(message, type = 'info') {
  const notification = document.createElement('div');
  notification.className = 'notification notification-' + type;
  notification.textContent = message;
  
  // Basic styles for notification
  notification.style.position = 'fixed';
  notification.style.bottom = '20px';
  notification.style.right = '20px';
  notification.style.padding = '15px 20px';
  notification.style.background = type === 'error' ? '#E74C3C' : (type === 'success' ? '#27AE60' : '#3498DB');
  notification.style.color = '#fff';
  notification.style.borderRadius = '4px';
  notification.style.zIndex = '9999';
  notification.style.transition = 'opacity 0.3s ease';
  notification.style.opacity = '0';
  
  document.body.appendChild(notification);
  
  setTimeout(() => {
    notification.style.opacity = '1';
  }, 100);
  
  setTimeout(() => {
    notification.style.opacity = '0';
    setTimeout(() => notification.remove(), 300);
  }, 3000);
}