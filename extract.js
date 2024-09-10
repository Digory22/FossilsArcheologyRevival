const fs = require('fs');

const files = fs.readdirSync('.', {recursive:true}).filter(a => a.endsWith('.java'));

let sizes = new Map(); 

for (const file of files) { 
    const data = fs.readFileSync(file); 
    if (!data.includes('this.setActualSize')) 
        continue; 
    
    const lines = data.toString().replace(/\r/g, '').split('\n'); 
    
    for (const line of lines) { 
        if (line.trim().includes('setActualSize(')) {
            const size = line.trim().replace('this.', '').replace('setActualSize(', '').replace(');', '');
            
            const split = file.split('\\');
            const fileName = split[split.length - 1].replace('.java', '');

            sizes.set(fileName, size);
        }
    } 
}

let lines = [];

for (const [clazz, size] of sizes) {
    lines.push(`FA_SIZES.put(${clazz}.class, new Vec2(${size}));`);
}

fs.writeFileSync('./sizes.txt', lines.join('\r\n'));