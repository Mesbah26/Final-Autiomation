@smoke @Functional @Regression
  Feature: Login funtion test
  Description: Users can successfully login with valid credentials 



  @Positive @Negative @Q_17 @Q_18
  Scenario Outline: As a Smarttech online baking user, login should success with valid credentials
 Given Open browser 
 And   Go to application 
 When    Put user "<User>" 
 And    Put password  "<Pass>" 
 And  Click the login button 
 Then     Validate  login 




   Examples: 
 | User  | Pass     | 
 | Admin | admin123 | 
 | admin | mesbah   | 