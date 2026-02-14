# Publish FoodFix to GitHub

The project is committed and ready to push. Follow these steps:

## 1. Create a new repository on GitHub

1. Go to [github.com/new](https://github.com/new)
2. Set **Repository name** to `FoodFix` (or another name you prefer)
3. Choose **Public**
4. Do **not** initialize with a README, .gitignore, or license (the project already has these)
5. Click **Create repository**

## 2. Add remote and push

Copy the commands GitHub shows, or run:

```bash
cd /Users/raghav/AndroidStudioProjects/FoodFix

# Replace YOUR_USERNAME with your GitHub username
git remote add origin https://github.com/YOUR_USERNAME/FoodFix.git

# Push to GitHub
git branch -M main
git push -u origin main
```

If you use SSH instead:

```bash
git remote add origin git@github.com:YOUR_USERNAME/FoodFix.git
git push -u origin main
```

## Optional: Install GitHub CLI for future use

```bash
brew install gh
gh auth login
```

Then you can create repos with: `gh repo create FoodFix --public --source=. --push`
