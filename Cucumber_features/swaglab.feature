Feature: swaglab every usernamee login 
@smoke
Scenario Outline:  verify user can login using each accepte user
Given lauch swaglab website
When enter username as "<uname>" and password "<pass>"
Then swaglab login should be successful
Examples:
|uname                   |pass               |
|standard_user           |secret_sauce       |
|locked_out_user         |secret_sauce       |
|problem_user            |secret_sauce       |
|performance_glitch_user |secret_sauce       |
|error_user              |secret_sauce       |
|visual_user             |secret_sauce       |



