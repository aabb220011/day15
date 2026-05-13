#!/usr/bin/env python3
"""
文件分类排序脚本
功能：根据文件扩展名将文件分类到不同文件夹
"""

import os
import shutil
from pathlib import Path


# 扩展名分类映射
CATEGORIES = {
    'images': ['.jpg', '.jpeg', '.png', '.gif', '.bmp', '.svg', '.webp'],
    'documents': ['.pdf', '.doc', '.docx', '.txt', '.md', '.xls', '.xlsx', '.ppt', '.pptx'],
    'archives': ['.zip', '.tar', '.gz', '.rar', '.7z'],
    'videos': ['.mp4', '.avi', '.mkv', '.mov', '.wmv', '.flv'],
    'music': ['.mp3', '.wav', '.flac', '.aac', '.ogg'],
    'code': ['.py', '.java', '.js', '.html', '.css', '.xml', '.json', '.yml', '.yaml'],
    'executables': ['.exe', '.msi', '.sh', '.bat', '.appimage']
}


def get_category(filename):
    """根据文件扩展名获取分类"""
    ext = Path(filename).suffix.lower()
    for category, extensions in CATEGORIES.items():
        if ext in extensions:
            return category
    return 'others'


def sort_files(source_dir, target_dir=None, dry_run=False):
    """
    将源目录中的文件按分类移动到目标目录
    
    Args:
        source_dir: 源目录
        target_dir: 目标目录（默认为源目录）
        dry_run: 是否仅预览，不实际移动
    """
    source_path = Path(source_dir)
    
    if not source_path.exists():
        print(f"错误：目录 {source_dir} 不存在")
        return
    
    target_path = Path(target_dir) if target_dir else source_path
    stats = defaultdict(int)
    
    for file_path in source_path.iterdir():
        if file_path.is_file():
            category = get_category(file_path.name)
            stats[category] += 1
            
            if not dry_run:
                category_dir = target_path / category
                category_dir.mkdir(exist_ok=True)
                
                dest_path = category_dir / file_path.name
                
                # 处理重名文件
                if dest_path.exists():
                    stem = file_path.stem
                    suffix = file_path.suffix
                    counter = 1
                    while dest_path.exists():
                        dest_path = category_dir / f"{stem}_{counter}{suffix}"
                        counter += 1
                
                shutil.move(str(file_path), str(dest_path))
                print(f"移动: {file_path.name} → {category}/{dest_path.name}")
    
    # 打印统计报告
    print("\n" + "=" * 50)
    print("文件分类统计:")
    print("=" * 50)
    for category, count in sorted(stats.items()):
        print(f"  {category}: {count} 个文件")
    print("=" * 50)
    
    if dry_run:
        print("\n[预览模式] 以上为预览结果，未实际移动文件")


def main():
    import argparse
    
    parser = argparse.ArgumentParser(description='按扩展名分类整理文件')
    parser.add_argument('source', help='源目录路径')
    parser.add_argument('--target', '-t', help='目标目录路径（默认为源目录）')
    parser.add_argument('--dry-run', '-n', action='store_true', help='预览模式，不实际移动文件')
    
    args = parser.parse_args()
    
    sort_files(args.source, args.target, args.dry_run)


if __name__ == "__main__":
    # 示例用法
    # python file_sorter.py ./downloads
    # python file_sorter.py ./downloads --target ./sorted
    # python file_sorter.py ./downloads --dry-run
    sort_files("./test_folder", dry_run=True)  # 预览示例