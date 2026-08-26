Prompt1-  
I need to implement this task:

"Build a Product Catalog with category, price range and rating filters, sorting and pagination on a static/mock dataset. Filters should combine correctly, reset cleanly, remain usable on mobile, show active filters and result count, and pagination should preserve the current query state."

Before writing any code, analyze this requirement like a senior software engineer.

First give me:

1. Functional requirements
2. Hidden/ambiguous requirements I should clarify or make assumptions about
3. Important edge cases
4. Acceptance criteria
5. Minimum viable product for a 120-minute coding challenge
6. Recommended implementation approach

Do not start coding yet. I want to understand the problem and avoid building unnecessary features.

Prompt2-
Based on the requirements above, design a simple production-quality architecture that I can realistically implement within a 120-minute coding challenge.

I want clean separation between:

* product data
* filtering logic
* sorting
* pagination
* application state
* UI components
* tests

Don't over-engineer it.

Explain the folder structure, responsibility of each important file/component, and how data should flow from filters to the final paginated product list.

Also explain how you would prevent filter, sorting and pagination state from interfering with each other.

After explaining, wait for my next instruction before generating the complete implementation.

Prompt 3
Please create the following file and folder structure inside the `src` directory for a React product catalog application. Generate the empty or baseline boilerplate code for each file according to its extension (.js, .jsx, .test.js):
src/
│
├── data/
│   └── products.js
│
├── utils/
│   ├── filterProducts.js
│   ├── sortProducts.js
│   └── paginateProducts.js
│
├── hooks/
│   └── useProductCatalog.js
│
├── components/
│   ├── ProductCatalog.jsx
│   ├── FilterPanel.jsx
│   ├── ActiveFilters.jsx
│   ├── SortDropdown.jsx
│   ├── ProductGrid.jsx
│   ├── ProductCard.jsx
│   ├── Pagination.jsx
│   └── EmptyState.jsx
│
├── tests/
│   ├── filterProducts.test.js
│   ├── sortProducts.test.js
│   └── paginateProducts.test.js
│
├── App.jsx
└── main.jsx

Prompt 4
My project structure is ready in VS Code. Let's start coding the Product Catalog task now.
Please first check the existing files and then implement the features one by one using the current structure. Don't change the architecture unless there is a real problem with it.

Start with the core MVP:
mock product data
category filter
min/max price
rating filter
sorting
pagination
result count
active filters
reset filters
no-results state
responsive UI

Keep the code clean and simple because I have limited time.
Give me the code for the files that need to be created or changed. Make sure the imports and exports work together.

Prompt 5
I’m getting an ENOENT error saying package.json cannot be found when I run npm start. Please check whether I’m running the command from the correct project directory. Don’t create a new package.json; first identify the existing project structure and tell me the correct command to run.

Prompt 6
I’m able to find the package.json now. Please inspect its scripts and tell me which command I should use to start this React project. Don’t assume npm start is available.

Prompt 7
I’m getting React is not defined in main.jsx. Please inspect the current file and fix the import/rendering issue without changing the existing project structure.

Prompt 8
The previous React error is fixed, but now I’m getting React is not defined in App.jsx. Please trace why this is happening and make the smallest required fix. Don’t rewrite the component.

Prompt 9
I’m getting does not provide an export named 'default' for App.jsx. Please compare the import in main.jsx with the export in App.jsx and fix the mismatch. Keep the current component structure.

Prompt 10
I’m getting products is not defined in App.jsx. There is already a products data file in the project. Please inspect its export and the App.jsx import, identify the mismatch, and fix it without duplicating the product data.

Prompt 11
The Vite server starts successfully, but the browser shows a completely blank page and there are no obvious console errors. Please trace the rendering flow from index.html → main.jsx → App.jsx → child components and identify why nothing is visible. Don’t make random changes; find the root cause first.

Prompt 12
The React content is displaying correctly, but the CSS is not being applied. Please inspect the existing CSS files and their imports. Don't create unnecessary CSS files; use the existing project structure and fix the actual import or selector issue.
 
Prompt 13
Vite says Failed to resolve import "./App.css" because App.css doesn't exist in this project. Please inspect the existing CSS structure and use the appropriate existing stylesheet instead of creating a duplicate file unnecessarily.

Prompt 14
That error is fixed and the application is running further now. Please don't rewrite the working code. Check the next runtime or UI issue and fix only what is necessary.

Prompt 15
I'm getting this error: Failed to resolve import "./App.css" from "src/App.jsx". Does the file exist? . Please first explain the root cause in simple terms, identify the exact file and line involved, and then provide the smallest safe fix. Don't modify unrelated files.

Prompt 16
The application is running, but I want to make sure there are no hidden issues before submission. Please inspect the current implementation for broken imports, undefined variables, incorrect exports, CSS import problems, and runtime errors. Fix only genuine problems and don't change the architecture unnecessarily.

Prompt 17
I'm getting Cannot read properties of undefined (reading 'createElement') at line 4 of App.jsx. Please inspect the React import and the code around the failing line. Identify why React is undefined, make the smallest required fix, and verify that the component renders correctly. Don't rewrite unrelated code.

Prompt 18
I'm getting The symbol "ProductCatalog" has already been declared in App.jsx. I have an imported ProductCatalog component from ./components/ProductCatalog. Please inspect the file and remove the duplicate declaration while keeping the existing component architecture. App.jsx should act as the parent component and render the imported ProductCatalog. Don't rewrite the ProductCatalog component itself.

Prompt 19
The MVP implementation is complete. Please inspect the project configuration and tell me the correct command to run the application. Check package.json first and don't assume the project uses npm start.

Prompt 18
Prompt 18
Prompt 18
Prompt 18
