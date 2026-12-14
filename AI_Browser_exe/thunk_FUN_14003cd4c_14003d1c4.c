// thunk_FUN_14003cd4c @ 14003d1c4

undefined8 thunk_FUN_14003cd4c(void)

{
  undefined8 *puVar1;
  wchar_t *pwVar2;
  undefined8 uVar3;
  undefined8 *puVar4;
  
  uVar3 = 0;
  if (DAT_140073f48 == (undefined8 *)0x0) {
    pwVar2 = (wchar_t *)FUN_140049544();
    if (pwVar2 == (wchar_t *)0x0) {
      FUN_1400403b4((LPVOID)0x0);
      uVar3 = 0xffffffff;
    }
    else {
      puVar4 = FUN_14003cecc(pwVar2);
      puVar1 = puVar4;
      if (puVar4 == (undefined8 *)0x0) {
        uVar3 = 0xffffffff;
        puVar4 = DAT_140073f48;
        puVar1 = DAT_140073f50;
      }
      DAT_140073f50 = puVar1;
      DAT_140073f48 = puVar4;
      FUN_1400403b4((LPVOID)0x0);
      FUN_1400403b4(pwVar2);
    }
  }
  else {
    uVar3 = 0;
  }
  return uVar3;
}

