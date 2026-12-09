package app;

import data_access.login_data_access.FileUserDataAccessObject;
import data_access.progress_tracker_data_access.FileProgressDataAccessObject;
import view.progress_tracker_view.ProgressView;
import entity.login_entity.UserFactory;
import interface_adapter.login_interface_adapter.ViewManagerModel;
import interface_adapter.login_interface_adapter.change_password.ChangePasswordViewModel;
import interface_adapter.login_interface_adapter.change_password.ChangePasswordController;
import interface_adapter.login_interface_adapter.change_password.ChangePasswordPresenter;
import interface_adapter.login_interface_adapter.home.HomeViewModel;
import interface_adapter.login_interface_adapter.login.LoginController;
import interface_adapter.login_interface_adapter.login.LoginPresenter;
import interface_adapter.login_interface_adapter.login.LoginViewModel;
import interface_adapter.login_interface_adapter.logout.LogoutController;
import interface_adapter.login_interface_adapter.logout.LogoutPresenter;
import interface_adapter.login_interface_adapter.signup.SignupController;
import interface_adapter.login_interface_adapter.signup.SignupPresenter;
import interface_adapter.login_interface_adapter.signup.SignupViewModel;
import interface_adapter.progress_tracker_interface_adapter.ProgressViewModel;
import interface_adapter.progress_tracker_interface_adapter.ViewProgressController;
import interface_adapter.progress_tracker_interface_adapter.ViewProgressPresenter;
import use_case.login_use_case.change_password.ChangePasswordInputBoundary;
import use_case.login_use_case.change_password.ChangePasswordInteractor;
import use_case.login_use_case.change_password.ChangePasswordOutputBoundary;
import use_case.login_use_case.login.LoginInputBoundary;
import use_case.login_use_case.login.LoginInteractor;
import use_case.login_use_case.login.LoginOutputBoundary;
import use_case.login_use_case.logout.LogoutInputBoundary;
import use_case.login_use_case.logout.LogoutInteractor;
import use_case.login_use_case.logout.LogoutOutputBoundary;
import use_case.login_use_case.signup.SignupInputBoundary;
import use_case.login_use_case.signup.SignupInteractor;
import use_case.login_use_case.signup.SignupOutputBoundary;
import use_case.progress_tracker_use_case.ViewProgressInputBoundary;
import use_case.progress_tracker_use_case.ViewProgressInteractor;
import use_case.progress_tracker_use_case.ViewProgressOutputBoundary;
import view.login_view.ChangePasswordView;
import view.login_view.HomeView;
import view.login_view.LoginView;
import view.login_view.SignupView;
import view.login_view.ViewManager;


import data_access.trivia_data_access.InMemoryTriviaSessionDataAccessObject;
import data_access.trivia_data_access.RetryingTriviaQuestionDataAccessObject;
import data_access.trivia_data_access.TriviaApiDataAccessObject;
import data_access.trivia_data_access.TriviaResultDataAccessObject;
import interface_adapter.trivia_interface_adapter.review_trivia_results.ReviewTriviaResultsController;
import interface_adapter.trivia_interface_adapter.review_trivia_results.ReviewTriviaResultsPresenter;
import interface_adapter.trivia_interface_adapter.start_trivia_quiz.StartTriviaQuizController;
import interface_adapter.trivia_interface_adapter.start_trivia_quiz.StartTriviaQuizPresenter;
import interface_adapter.trivia_interface_adapter.submit_trivia_answer.SubmitTriviaAnswerController;
import interface_adapter.trivia_interface_adapter.submit_trivia_answer.SubmitTriviaAnswerPresenter;
import interface_adapter.trivia_interface_adapter.TriviaViewModel;
import use_case.trivia_use_case.review_trivia_results.ReviewTriviaResultsInputBoundary;
import use_case.trivia_use_case.review_trivia_results.ReviewTriviaResultsInteractor;
import use_case.trivia_use_case.start_trivia_quiz.StartTriviaQuizInputBoundary;
import use_case.trivia_use_case.start_trivia_quiz.StartTriviaQuizInteractor;
import use_case.trivia_use_case.submit_trivia_answer.SubmitTriviaAnswerInputBoundary;
import use_case.trivia_use_case.submit_trivia_answer.SubmitTriviaAnswerInteractor;
import view.trivia_view.TriviaView;


import javax.swing.*;
import java.awt.*;

public class AppBuilder {
    /** How many times to try loading trivia questions before showing an error. */
    private static final int TRIVIA_API_MAX_ATTEMPTS = 3;
    /** How long to wait between attempts to load trivia questions, in milliseconds. */
    private static final long TRIVIA_API_RETRY_DELAY_MILLIS = 1000;

    private final JPanel cardPanel = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    final UserFactory userFactory = new UserFactory();
    final ViewManagerModel viewManagerModel = new ViewManagerModel();
    ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);
    final FileProgressDataAccessObject progressDataAccessObject =
            new FileProgressDataAccessObject("scores.csv");
    private ProgressViewModel progressViewModel;
    private ProgressView progressView;

    // set which data access implementation to use, can be any
    // of the classes from the data_access package
    // DAO version using local file storage
    final FileUserDataAccessObject userDataAccessObject = new FileUserDataAccessObject("users.csv", userFactory);

    private SignupView signupView;
    private SignupViewModel signupViewModel;
    private LoginViewModel loginViewModel;
    private LoginView loginView;
    private HomeViewModel homeViewModel;
    private HomeView homeView;
    private ChangePasswordView changePasswordView;
    private ChangePasswordViewModel changePasswordViewModel;

    // One trivia session store shared by the Start, Submit Answer, and Review Results use cases.
    final InMemoryTriviaSessionDataAccessObject triviaSessionDataAccessObject =
            new InMemoryTriviaSessionDataAccessObject();
    private TriviaViewModel triviaViewModel;
    private TriviaView triviaView;

    public AppBuilder() {
        cardPanel.setLayout(cardLayout);
    }

    public AppBuilder addSignupView() {
        signupViewModel = new SignupViewModel();
        signupView = new SignupView(signupViewModel);
        cardPanel.add(signupView, SignupViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addLoginView() {
        loginViewModel = new LoginViewModel();
        loginView = new LoginView(loginViewModel, viewManagerModel);
        cardPanel.add(loginView, LoginViewModel.VIEW_NAME);
        return this;
    }


    public AppBuilder addHomeView() {
        homeViewModel = new HomeViewModel();
        homeView = new HomeView(homeViewModel, viewManagerModel);
        cardPanel.add(homeView, HomeViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addChangePasswordView() {
        changePasswordViewModel = new ChangePasswordViewModel();
        changePasswordView = new ChangePasswordView(changePasswordViewModel);
        cardPanel.add(changePasswordView, ChangePasswordViewModel.VIEW_NAME);
        homeView.setChangePasswordViewModel(changePasswordViewModel);
        return this;
    }

    public AppBuilder addSignupUseCase() {
        final SignupOutputBoundary signupOutputBoundary = new SignupPresenter(viewManagerModel,
                signupViewModel, loginViewModel);
        final SignupInputBoundary userSignupInteractor = new SignupInteractor(
                userDataAccessObject, signupOutputBoundary, userFactory);

        SignupController controller = new SignupController(userSignupInteractor);
        signupView.setSignupController(controller);
        return this;
    }

    public AppBuilder addLoginUseCase() {
        final LoginOutputBoundary loginOutputBoundary = new LoginPresenter(viewManagerModel,
                homeViewModel, loginViewModel);
        final LoginInputBoundary loginInteractor = new LoginInteractor(
                userDataAccessObject, loginOutputBoundary);

        LoginController loginController = new LoginController(loginInteractor);
        loginView.setLoginController(loginController);
        return this;
    }

    public AppBuilder addChangePasswordUseCase() {
        final ChangePasswordOutputBoundary changePasswordOutputBoundary = new ChangePasswordPresenter(changePasswordViewModel);

        final ChangePasswordInputBoundary changePasswordInteractor =
                new ChangePasswordInteractor(userDataAccessObject, changePasswordOutputBoundary, userFactory);

        ChangePasswordController changePasswordController = new ChangePasswordController(changePasswordInteractor);
        changePasswordView.setChangePasswordController(changePasswordController);
        return this;
    }

    /**
     * Adds the Logout Use Case to the application.
     * @return this builder
     */
    public AppBuilder addLogoutUseCase() {
        final LogoutOutputBoundary logoutOutputBoundary = new LogoutPresenter(viewManagerModel,
                homeViewModel, loginViewModel);

        final LogoutInputBoundary logoutInteractor =
                new LogoutInteractor(userDataAccessObject, logoutOutputBoundary);

        final LogoutController logoutController = new LogoutController(logoutInteractor);
        homeView.setLogoutController(logoutController);
        changePasswordView.setLogoutController(logoutController);
        return this;
    }

    /**
     * Adds the Trivia Challenge screen.
     * @return this builder
     */
    public AppBuilder addTriviaView() {
        triviaViewModel = new TriviaViewModel();
        triviaView = new TriviaView(triviaViewModel, viewManagerModel);
        cardPanel.add(triviaView, TriviaViewModel.VIEW_NAME);
        return this;
    }

    /**
     * Adds the Memory Game screen.
     * @return this builder
     */
    public AppBuilder addMemoryGameView() {
        MemoryGameBuilder memoryGameBuilder = new MemoryGameBuilder();
        JPanel memoryGamePanel = memoryGameBuilder.buildPanel(() -> {
            viewManagerModel.setState(HomeViewModel.VIEW_NAME);
            viewManagerModel.notifyViewChanged();
        }, progressDataAccessObject,
                () -> homeViewModel.getState().getUsername());
        cardPanel.add(memoryGamePanel, HomeViewModel.MEMORY_VIEW_NAME);
        return this;
    }

    /**
     * Adds the Start Trivia Quiz Use Case to the application.
     * @return this builder
     */
    public AppBuilder addStartTriviaQuizUseCase() {
        final StartTriviaQuizInputBoundary startTriviaQuizInteractor = new StartTriviaQuizInteractor(
                new RetryingTriviaQuestionDataAccessObject(new TriviaApiDataAccessObject(),
                        TRIVIA_API_MAX_ATTEMPTS, TRIVIA_API_RETRY_DELAY_MILLIS),
                triviaSessionDataAccessObject,
                new StartTriviaQuizPresenter(triviaViewModel));

        triviaView.setStartTriviaQuizController(new StartTriviaQuizController(startTriviaQuizInteractor));
        return this;
    }

    /**
     * Adds the Submit Trivia Answer Use Case to the application.
     * @return this builder
     */
    public AppBuilder addSubmitTriviaAnswerUseCase() {
        final SubmitTriviaAnswerInputBoundary submitTriviaAnswerInteractor = new SubmitTriviaAnswerInteractor(
                triviaSessionDataAccessObject,
                new SubmitTriviaAnswerPresenter(triviaViewModel),
                new TriviaResultDataAccessObject(userDataAccessObject, progressDataAccessObject));

        triviaView.setSubmitTriviaAnswerController(new SubmitTriviaAnswerController(submitTriviaAnswerInteractor));
        return this;
    }

    /**
     * Adds the Review Trivia Results Use Case to the application.
     * @return this builder
     */
    public AppBuilder addReviewTriviaResultsUseCase() {
        final ReviewTriviaResultsInputBoundary reviewTriviaResultsInteractor = new ReviewTriviaResultsInteractor(
                triviaSessionDataAccessObject, new ReviewTriviaResultsPresenter(triviaViewModel));

        triviaView.setReviewTriviaResultsController(new ReviewTriviaResultsController(reviewTriviaResultsInteractor));
        return this;
    }

    public AppBuilder addProgressView() {
        progressViewModel = new ProgressViewModel();
        progressView = new ProgressView(progressViewModel, viewManagerModel);
        cardPanel.add(progressView, ProgressViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addViewProgressUseCase() {
        ViewProgressOutputBoundary presenter = new ViewProgressPresenter(progressViewModel);
        ViewProgressInputBoundary interactor =
                new ViewProgressInteractor(progressDataAccessObject, presenter);
        ViewProgressController controller = new ViewProgressController(interactor);
        progressView.setViewProgressController(controller);
        if (homeView != null) {
            homeView.setProgressViewModel(progressViewModel);
            homeView.setProgressView(progressView);
        }
        return this;
    }

    public JFrame build() {
        return build(SignupViewModel.VIEW_NAME);
    }

    /**
     * Builds the application window, starting on the given view.
     * @param initialViewName the VIEW_NAME of the screen to show first
     * @return the application window
     */
    public JFrame build(String initialViewName) {
        final JFrame application = new JFrame("NeuroArcade");
        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        application.add(cardPanel);

        viewManagerModel.setState(initialViewName);
        viewManagerModel.notifyViewChanged();

        return application;
    }


}
