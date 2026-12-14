// FUN_140046f98 @ 140046f98

uint FUN_140046f98(void)

{
  return *(uint *)(*(longlong *)((longlong)Self + 0x60) + 0xbc) >> 8 & 0xffffff01;
}

