// FUN_140041350 @ 140041350

uint FUN_140041350(void)

{
  uint uVar1;
  
  uVar1 = _get_fpsr();
  return uVar1 & 0x3f;
}

