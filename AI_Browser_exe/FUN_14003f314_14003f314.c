// FUN_14003f314 @ 14003f314

uint FUN_14003f314(uint param_1)

{
  uint uVar1;
  ulong *puVar2;
  
  if (param_1 < 2) {
    LOCK();
    UNLOCK();
    uVar1 = DAT_140073fa8;
    DAT_140073fa8 = param_1;
  }
  else {
    puVar2 = __doserrno();
    *puVar2 = 0x16;
    FUN_14002d030();
    uVar1 = 0xffffffff;
  }
  return uVar1;
}

