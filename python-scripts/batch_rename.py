#!/usr/bin/env python3
"""
批量重命名脚本
功能：给指定目录下的所有文件添加前缀或后缀
"""

import os
import argparse
from pathlib import Path


def batch_rename_prefix(directory, prefix):
    """批量重命名文件，添加前缀"""
    count = 0
    directory = Path(directory)
    
    if not directory.exists():
        print(f"错误：目录 {directory} 不存在")
        return
    
    for file_path in directory.iterdir():
        if file_path.is_file():
            old_name = file_path.name
            new_name = f"{prefix}_{old_name}"
            new_path = directory / new_name
            
            os.rename(str(file_path), str(new_path))
            print(f"重命名: {old_name} → {new_name}")
            count += 1
    
    print(f"\n完成！共重命名 {count} 个文件")


def batch_rename_suffix(directory, suffix):
    """批量重命名文件，添加后缀（扩展名前）"""
    count = 0
    directory = Path(directory)
    
    if not directory.exists():
        print(f"错误：目录 {directory} 不存在")
        return
    
    for file_path in directory.iterdir():
        if file_path.is_file():
            old_name = file_path.name
            stem = file_path.stem
            extension = file_path.suffix
            new_name = f"{stem}{suffix}{extension}"
            new_path = directory / new_name
            
            os.rename(str(file_path), str(new_path))
            print(f"重命名: {old_name} → {new_name}")
            count += 1
    
    print(f"\n完成！共重命名 {count} 个文件")


def main():
    parser = argparse.ArgumentParser(description='批量重命名文件')
    parser.add_argument('directory', help='目标目录路径')
    parser.add_argument('--prefix', help='添加前缀')
    parser.add_argument('--suffix', help='添加后缀（扩展名前）')
    
    args = parser.parse_args()
    
    if args.prefix:
        batch_rename_prefix(args.directory, args.prefix)
    elif args.suffix:
        batch_rename_suffix(args.directory, args.suffix)
    else:
        print("请指定 --prefix 或 --suffix 参数")


if __name__ == "__main__":
    # 示例用法
    # python batch_rename.py ./logs --prefix 2024
    # python batch_rename.py ./files --suffix _backup
    main()