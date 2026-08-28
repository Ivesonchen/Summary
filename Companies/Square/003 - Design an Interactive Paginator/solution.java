public class Paginator {
    private int totalPages;
    private int visibleCount;
    private int currentPage;

    public Paginator(int totalPages, int visibleCount, int currentPage) {
        this.totalPages = totalPages;
        this.visibleCount = visibleCount;
        this.currentPage = currentPage;
    }

    public String renderPagination() {
        StringBuilder result = new StringBuilder();

        int startPage, endPage;
        if (totalPages <= visibleCount) {
            startPage = 1;
            endPage = totalPages;
        } else {
            int half = visibleCount / 2;
            startPage = currentPage - half;
            endPage = startPage + visibleCount - 1;

            if (startPage < 1) {
                startPage = 1;
                endPage = visibleCount;
            }
            if (endPage > totalPages) {
                endPage = totalPages;
                startPage = totalPages - visibleCount + 1;
            }
        }

        if (currentPage > 1) {
            result.append("< ");
        }

        for (int page = startPage; page <= endPage; page++) {
            result.append(page);
            if (page == currentPage) {
                result.append("*");
            }
            if (page < endPage) {
                result.append(" ");
            }
        }

        if (currentPage < totalPages) {
            result.append(" >");
        }

        return result.toString();
    }

    public String left() {
        if (currentPage > 1) {
            currentPage--;
        }
        return renderPagination();
    }

    public String right() {
        if (currentPage < totalPages) {
            currentPage++;
        }
        return renderPagination();
    }

    public String jump(int pageNumber) {
        // make sure the pageNumber is within the valid range
        currentPage = Math.max(1, Math.min(pageNumber, totalPages));
        return renderPagination();
    }
}
