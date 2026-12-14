// FUN_140050528 @ 140050528

LPCWSTR FUN_140050528(LPCSTR param_1,LPCSTR param_2)

{
  uint uVar1;
  undefined8 uVar2;
  UINT UVar3;
  LPCWSTR pWVar4;
  LPCWSTR pWVar5;
  UINT UVar6;
  undefined1 local_res18 [8];
  longlong local_98;
  longlong local_90;
  char local_80;
  undefined8 local_78;
  undefined8 local_70;
  LPCWSTR local_68;
  undefined8 local_60;
  undefined8 local_58;
  char local_50;
  undefined8 local_48;
  undefined8 local_40;
  LPCWSTR local_38;
  undefined8 local_30;
  undefined8 local_28;
  char local_20;
  
  pWVar4 = (LPCWSTR)0x0;
  local_48 = 0;
  local_40 = 0;
  local_38 = (LPCWSTR)0x0;
  local_30 = 0;
  UVar6 = 0;
  local_28 = 0;
  local_20 = '\0';
  local_78 = 0;
  local_70 = 0;
  local_68 = (LPCWSTR)0x0;
  local_60 = 0;
  local_58 = 0;
  local_50 = '\0';
  _LocaleUpdate::_LocaleUpdate((_LocaleUpdate *)&local_98,(__crt_locale_pointers *)0x0);
  UVar3 = 0xfde9;
  if (*(int *)(local_90 + 0xc) == 0xfde9) {
    if (local_80 != '\0') {
      *(uint *)(local_98 + 0x3a8) = *(uint *)(local_98 + 0x3a8) & 0xfffffffd;
    }
  }
  else {
    uVar2 = FUN_140041940();
    if ((int)uVar2 == 0) {
      if (local_80 != '\0') {
        *(uint *)(local_98 + 0x3a8) = *(uint *)(local_98 + 0x3a8) & 0xfffffffd;
      }
      UVar3 = 1;
    }
    else {
      UVar3 = UVar6;
      if (local_80 != '\0') {
        *(uint *)(local_98 + 0x3a8) = *(uint *)(local_98 + 0x3a8) & 0xfffffffd;
      }
    }
  }
  uVar1 = FUN_14003af64(param_1,(longlong)&local_48,local_res18,UVar3);
  pWVar5 = pWVar4;
  if (uVar1 == 0) {
    _LocaleUpdate::_LocaleUpdate((_LocaleUpdate *)&local_98,(__crt_locale_pointers *)0x0);
    if (*(int *)(local_90 + 0xc) == 0xfde9) {
      UVar6 = 0xfde9;
      if (local_80 != '\0') {
        *(uint *)(local_98 + 0x3a8) = *(uint *)(local_98 + 0x3a8) & 0xfffffffd;
      }
    }
    else {
      uVar2 = FUN_140041940();
      if ((int)uVar2 == 0) {
        if (local_80 != '\0') {
          *(uint *)(local_98 + 0x3a8) = *(uint *)(local_98 + 0x3a8) & 0xfffffffd;
        }
        UVar6 = 1;
      }
      else if (local_80 != '\0') {
        *(uint *)(local_98 + 0x3a8) = *(uint *)(local_98 + 0x3a8) & 0xfffffffd;
      }
    }
    uVar1 = FUN_14003af64(param_2,(longlong)&local_78,local_res18,UVar6);
    pWVar5 = local_68;
    if (uVar1 == 0) {
      uVar1 = SetEnvironmentVariableW(local_38,local_68);
      pWVar4 = (LPCWSTR)(ulonglong)uVar1;
    }
  }
  if (local_50 != '\0') {
    FUN_1400403b4(pWVar5);
  }
  if (local_20 != '\0') {
    FUN_1400403b4(local_38);
  }
  return pWVar4;
}

