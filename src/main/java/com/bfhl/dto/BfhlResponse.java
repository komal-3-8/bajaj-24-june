import java.util.List;
public class BfhlResponse {

    private boolean isSuccess;
    private String userId;
    private String email;
    private String rollNumber;
    private List<String> oddNumbers;
    private List<String> evenNumbers;
    private List<String> alphabets;
    private List<String> specialCharacters;
    private List<String> primeNumbers;
    private int sum;
    private String concatString;

    // Getters
    public boolean isSuccess() { return isSuccess; }
    public String getUserId() { return userId; }
    public String getEmail() { return email; }
    public String getRollNumber() { return rollNumber; }
    public List<String> getOddNumbers() { return oddNumbers; }
    public List<String> getEvenNumbers() { return evenNumbers; }
    public List<String> getAlphabets() { return alphabets; }
    public List<String> getSpecialCharacters() { return specialCharacters; }
    public List<String> getPrimeNumbers() { return primeNumbers; }
    public int getSum() { return sum; }
    public String getConcatString() { return concatString; }

    // Setters
    public void setSuccess(boolean success) { isSuccess = success; }
    public void setUserId(String userId) { this.userId = userId; }
    public void setEmail(String email) { this.email = email; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
    public void setOddNumbers(List<String> oddNumbers) { this.oddNumbers = oddNumbers; }
    public void setEvenNumbers(List<String> evenNumbers) { this.evenNumbers = evenNumbers; }
    public void setAlphabets(List<String> alphabets) { this.alphabets = alphabets; }
    public void setSpecialCharacters(List<String> specialCharacters) { this.specialCharacters = specialCharacters; }
    public void setPrimeNumbers(List<String> primeNumbers) { this.primeNumbers = primeNumbers; }
    public void setSum(int sum) { this.sum = sum; }
    public void setConcatString(String concatString) { this.concatString = concatString; }
}