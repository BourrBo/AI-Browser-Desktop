// FUN_14003ccd8 @ 14003ccd8

undefined8 FUN_14003ccd8(void)

{
  undefined8 *puVar1;
  LPSTR pCVar2;
  undefined8 uVar3;
  undefined8 *puVar4;
  
  uVar3 = 0;
  if (DAT_140073f40 == (undefined8 *)0x0) {
    __acrt_initialize_multibyte();
    pCVar2 = FUN_140049434();
    if (pCVar2 == (LPSTR)0x0) {
      FUN_1400403b4((LPVOID)0x0);
      uVar3 = 0xffffffff;
    }
    else {
      puVar4 = FUN_14003cdbc(pCVar2);
      puVar1 = puVar4;
      if (puVar4 == (undefined8 *)0x0) {
        uVar3 = 0xffffffff;
        puVar4 = DAT_140073f40;
        puVar1 = DAT_140073f58;
      }
      DAT_140073f58 = puVar1;
      DAT_140073f40 = puVar4;
      FUN_1400403b4((LPVOID)0x0);
      FUN_1400403b4(pCVar2);
    }
  }
  else {
    uVar3 = 0;
  }
  return uVar3;
}

