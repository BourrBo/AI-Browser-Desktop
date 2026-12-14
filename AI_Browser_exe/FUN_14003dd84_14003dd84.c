// FUN_14003dd84 @ 14003dd84

undefined4 FUN_14003dd84(void)

{
  undefined4 uVar1;
  
  uVar1 = DAT_140073fa4;
  LOCK();
  DAT_140073fa4 = 1;
  UNLOCK();
  return uVar1;
}

