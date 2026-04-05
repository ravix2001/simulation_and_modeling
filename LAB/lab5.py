# Observed frequencies
observed = [20, 30, 45, 55]

# Total observations
total = 0
for value in observed:
    total = total + value

# Number of categories
n = len(observed)

# Expected frequency for each category
expected = total / n

# Chi-square calculation
chi_square = 0

for o in observed:
    e = expected
    chi_square = chi_square + ((o - e)**2) / e

# Degrees of freedom
df = n - 1

print("Observed values:", observed)
print("Expected value for each category:", expected)
print("Chi-Square Statistic:", chi_square)
print("Degrees of Freedom:", df)