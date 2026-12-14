// FUN_14004d388 @ 14004d388

byte FUN_14004d388(uint param_1)

{
  ulong *puVar1;
  
  if (param_1 == 0xfffffffe) {
    puVar1 = __doserrno();
    *puVar1 = 9;
  }
  else {
    if ((-1 < (int)param_1) && (param_1 < DAT_140074570)) {
      return *(byte *)((&DAT_140074170)[(ulonglong)(longlong)(int)param_1 >> 6] + 0x38 +
                      (ulonglong)(param_1 & 0x3f) * 0x48) & 0x40;
    }
    puVar1 = __doserrno();
    *puVar1 = 9;
    FUN_14002d030();
  }
  return 0;
}

