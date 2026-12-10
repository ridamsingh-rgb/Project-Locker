package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HomePage extends JFrame {

    private final Color NAVY = new Color(25, 42, 86);
    private final Color GOLD = new Color(216, 161, 95);
    private final Color BACKGROUND = new Color(245, 247, 252);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(75, 85, 105);

    private final CardLayout cardLayout;
    private final JPanel cardContainer;

    public HomePage() {

        setTitle("Project Locker");
        setSize(1200, 800);
        setMinimumSize(new Dimension(1000, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardContainer = new JPanel(cardLayout);

        // HOME PAGE
        cardContainer.add(createHomePanel(), "HOME");

        // ADMIN LOGIN PAGE
        AdminLogin loginPanel = new AdminLogin(
                this,
                this::showHomePage
        );

        cardContainer.add(loginPanel, "LOGIN");

        add(cardContainer);

        cardLayout.show(cardContainer, "HOME");

        setVisible(true);
    }

    // HOME PAGE PANEL
    private JPanel createHomePanel() {

        JPanel homePanel = new JPanel(new BorderLayout());

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(18, 40, 18, 40));

        JLabel logo = new JLabel("PROJECT LOCKER");
        logo.setFont(new Font("Arial", Font.BOLD, 27));
        logo.setForeground(WHITE);

        JPanel navigation = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 20, 5)
        );

        navigation.setOpaque(false);

        JButton homeButton = createNavButton("Home");
        JButton exploreButton = createNavButton("Explore Projects");
        JButton adminButton = createNavButton("Admin Login");

        navigation.add(homeButton);
        navigation.add(exploreButton);
        navigation.add(adminButton);

        header.add(logo, BorderLayout.WEST);
        header.add(navigation, BorderLayout.EAST);

        homePanel.add(header, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(
                new BoxLayout(mainPanel, BoxLayout.Y_AXIS)
        );

        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(
                new EmptyBorder(30, 40, 25, 40)
        );

        // HERO SECTION
        GradientPanel hero = new GradientPanel();

        hero.setLayout(new BorderLayout(30, 20));
        hero.setBorder(
                new EmptyBorder(55, 55, 55, 55)
        );

        hero.setPreferredSize(new Dimension(1100, 450));
        hero.setMinimumSize(new Dimension(900, 450));
        hero.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 450)
        );

        JPanel heroText = new JPanel();

        heroText.setLayout(
                new BoxLayout(heroText, BoxLayout.Y_AXIS)
        );

        heroText.setOpaque(false);

        JLabel welcome = new JLabel(
                "WELCOME TO PROJECT LOCKER"
        );

        welcome.setFont(new Font("Arial", Font.BOLD, 15));
        welcome.setForeground(GOLD);

        JLabel heading = new JLabel(
                "<html>Discover.<br>Explore.<br>Learn.</html>"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 43));
        heading.setForeground(WHITE);

        JLabel description = new JLabel(
                "<html><div style='width:400px;'>"
                        + "A centralized platform to explore, "
                        + "discover and manage student academic projects."
                        + "</div></html>"
        );

        description.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        description.setForeground(
                new Color(225, 230, 240)
        );

        JButton exploreMain = new JButton("Explore Projects");

        exploreMain.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        exploreMain.setBackground(GOLD);
        exploreMain.setForeground(NAVY);
        exploreMain.setFocusPainted(false);
        exploreMain.setBorderPainted(false);

        exploreMain.setPreferredSize(new Dimension(190, 50));
        exploreMain.setMinimumSize(new Dimension(190, 50));
        exploreMain.setMaximumSize(new Dimension(190, 50));

        exploreMain.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        heroText.add(welcome);
        heroText.add(Box.createVerticalStrut(22));
        heroText.add(heading);
        heroText.add(Box.createVerticalStrut(15));
        heroText.add(description);
        heroText.add(Box.createVerticalStrut(25));
        heroText.add(exploreMain);

        hero.add(heroText, BorderLayout.CENTER);

        // HERO RIGHT CARD
        JPanel rightCard = new JPanel();

        rightCard.setLayout(
                new BoxLayout(rightCard, BoxLayout.Y_AXIS)
        );

        rightCard.setBackground(
                new Color(255, 255, 255, 35)
        );

        rightCard.setBorder(
                new EmptyBorder(30, 25, 30, 25)
        );

        rightCard.setPreferredSize(new Dimension(250, 230));

        JLabel cardIcon = new JLabel("PROJECTS");

        cardIcon.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        cardIcon.setForeground(GOLD);

        cardIcon.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel cardTitle = new JLabel(
                "<html><div style='text-align:center;'>"
                        + "Your Academic<br>Project Hub"
                        + "</div></html>"
        );

        cardTitle.setFont(
                new Font("Arial", Font.BOLD, 23)
        );

        cardTitle.setForeground(WHITE);

        cardTitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        JLabel cardDescription = new JLabel(
                "<html><div style='text-align:center;'>"
                        + "Explore student projects<br>"
                        + "and discover new ideas."
                        + "</div></html>"
        );

        cardDescription.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        cardDescription.setForeground(
                new Color(225, 230, 240)
        );

        cardDescription.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        rightCard.add(cardIcon);
        rightCard.add(Box.createVerticalStrut(25));
        rightCard.add(cardTitle);
        rightCard.add(Box.createVerticalStrut(18));
        rightCard.add(cardDescription);

        hero.add(rightCard, BorderLayout.EAST);

        mainPanel.add(hero);
        mainPanel.add(Box.createVerticalStrut(30));

        // FEATURES HEADING
        JLabel featuresHeading = new JLabel(
                "What You Can Do",
                SwingConstants.CENTER
        );

        featuresHeading.setFont(
                new Font("Arial", Font.BOLD, 49)
        );

        featuresHeading.setForeground(NAVY);

        featuresHeading.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        featuresHeading.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 60)
        );

        mainPanel.add(featuresHeading);
        mainPanel.add(Box.createVerticalStrut(20));

        // FEATURE CARDS
        JPanel featuresPanel = new JPanel(
                new GridLayout(1, 3, 20, 0)
        );

        featuresPanel.setBackground(BACKGROUND);

        featuresPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 155)
        );

        featuresPanel.add(createFeatureCard(
                "Explore Projects",
                "Discover academic projects and explore their details."
        ));

        featuresPanel.add(createFeatureCard(
                "Easy Navigation",
                "Find projects through different search options."
        ));

        featuresPanel.add(createFeatureCard(
                "Project Management",
                "Manage and organize project information efficiently."
        ));

        mainPanel.add(featuresPanel);

        // SCROLL PANE
        JScrollPane scrollPane = new JScrollPane(mainPanel);

        scrollPane.setBorder(null);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        scrollPane.getVerticalScrollBar().setUnitIncrement(20);

        homePanel.add(scrollPane, BorderLayout.CENTER);

        // FOOTER
        JPanel footer = new JPanel(new BorderLayout());

        footer.setBackground(NAVY);

        footer.setBorder(
                new EmptyBorder(17, 30, 17, 30)
        );

        JLabel footerText = new JLabel(
                "PROJECT LOCKER  |  Student Academic Project Repository",
                SwingConstants.CENTER
        );

        footerText.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        footerText.setForeground(WHITE);

        footer.add(footerText, BorderLayout.CENTER);

        homePanel.add(footer, BorderLayout.SOUTH);

        // BUTTON FUNCTIONALITY

        homeButton.addActionListener(e -> showHomePage());

        exploreButton.addActionListener(
                e -> openExploreProjects()
        );

        exploreMain.addActionListener(
                e -> openExploreProjects()
        );

        adminButton.addActionListener(
                e -> openAdminLogin()
        );

        return homePanel;
    }

    // NAVIGATION BUTTON
    private JButton createNavButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        button.setForeground(WHITE);
        button.setBackground(NAVY);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // FEATURE CARD
    private JPanel createFeatureCard(
            String title,
            String description
    ) {

        JPanel card = new JPanel(
                new BorderLayout(10, 12)
        );

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(225, 228, 235)
                        ),
                        new EmptyBorder(22, 20, 22, 20)
                )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 17)
        );

        titleLabel.setForeground(NAVY);

        JLabel descriptionLabel = new JLabel(
                "<html>" + description + "</html>"
        );

        descriptionLabel.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        descriptionLabel.setForeground(TEXT);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(descriptionLabel, BorderLayout.CENTER);

        return card;
    }

    // EXPLORE PROJECTS
    private void openExploreProjects() {

        new SearchAndFilterProjects();
    }

    // OPEN ADMIN LOGIN IN SAME WINDOW
    private void openAdminLogin() {

        cardLayout.show(cardContainer, "LOGIN");
    }

    // BACK TO HOME
    public void showHomePage() {

        cardLayout.show(cardContainer, "HOME");
    }

    // GRADIENT BACKGROUND
    class GradientPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            GradientPaint gradient = new GradientPaint(
                    0, 0, NAVY,
                    getWidth(), getHeight(),
                    new Color(65, 82, 135)
            );

            g2.setPaint(gradient);

            g2.fillRoundRect(
                    0, 0,
                    getWidth(),
                    getHeight(),
                    25, 25
            );

            g2.dispose();
        }
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(HomePage::new);
    }
}