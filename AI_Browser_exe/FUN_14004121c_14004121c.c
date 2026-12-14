// FUN_14004121c @ 14004121c

byte FUN_14004121c(ulonglong param_1)

{
  ushort uVar1;
  
  if ((int)(param_1 >> 0x20) == 0x7ff00000) {
    if ((int)param_1 == 0) {
      return 1;
    }
  }
  else if (param_1 == 0xfff0000000000000) {
    return 2;
  }
  uVar1 = (ushort)(param_1 >> 0x30) & 0x7ff8;
  if (uVar1 == 0x7ff8) {
    return 3;
  }
  if (uVar1 != 0x7ff0) {
    return 0;
  }
  if ((param_1 >> 0x20 & 0x7ffff) != 0) {
    return 4;
  }
  return -((int)param_1 != 0) & 4;
}

