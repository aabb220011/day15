#!/usr/bin/env python3
"""
日志分析脚本
功能：统计日志文件中各种级别的日志数量
"""

import re
import argparse
from collections import defaultdict
from pathlib import Path


def analyze_log(log_file, patterns=None):
    """
    分析日志文件
    
    Args:
        log_file: 日志文件路径
        patterns: 自定义匹配模式字典，默认匹配 ERROR/WARN/INFO/DEBUG
    """
    if patterns is None:
        patterns = {
            'ERROR': r'ERROR',
            'WARN': r'WARN|WARNING',
            'INFO': r'INFO',
            'DEBUG': r'DEBUG'
        }
    
    counts = defaultdict(int)
    total_lines = 0
    
    log_path = Path(log_file)
    
    if not log_path.exists():
        print(f"错误：文件 {log_file} 不存在")
        return None
    
    with open(log_path, 'r', encoding='utf-8', errors='ignore') as f:
        for line in f:
            total_lines += 1
            for level, pattern in patterns.items():
                if re.search(pattern, line, re.IGNORECASE):
                    counts[level] += 1
                    break
    
    return {
        'total_lines': total_lines,
        'counts': dict(counts)
    }


def count_errors(log_file):
    """统计ERROR出现次数（简化版）"""
    count = 0
    with open(log_file, 'r', encoding='utf-8', errors='ignore') as f:
        for line in f:
            if 'ERROR' in line:
                count += 1
    return count


def print_report(result, log_file):
    """打印分析报告"""
    if result is None:
        return
    
    print("=" * 50)
    print(f"日志分析报告: {log_file}")
    print("=" * 50)
    print(f"总行数: {result['total_lines']}")
    print("-" * 50)
    print("日志级别分布:")
    
    for level, count in sorted(result['counts'].items()):
        percentage = (count / result['total_lines']) * 100 if result['total_lines'] > 0 else 0
        print(f"  {level}: {count} 次 ({percentage:.2f}%)")
    
    print("=" * 50)


def main():
    parser = argparse.ArgumentParser(description='分析日志文件')
    parser.add_argument('log_file', help='日志文件路径')
    parser.add_argument('--simple', action='store_true', help='仅统计ERROR次数')
    
    args = parser.parse_args()
    
    if args.simple:
        error_count = count_errors(args.log_file)
        print(f"文件 {args.log_file} 中 ERROR 出现次数: {error_count}")
    else:
        result = analyze_log(args.log_file)
        print_report(result, args.log_file)


if __name__ == "__main__":
    # 示例用法
    # python log_analyzer.py /var/log/app.log
    # python log_analyzer.py app.log --simple
    main()