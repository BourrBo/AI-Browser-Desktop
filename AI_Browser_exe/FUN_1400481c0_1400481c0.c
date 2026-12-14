// FUN_1400481c0 @ 1400481c0

int FUN_1400481c0(WCHAR *param_1,WCHAR *param_2,__crt_locale_pointers *param_3)

{
  WCHAR WVar1;
  ushort uVar2;
  ushort extraout_AX;
  ushort uVar3;
  ushort extraout_AX_00;
  int iVar4;
  ulong *puVar5;
  longlong lVar6;
  ulonglong uVar7;
  longlong local_38;
  longlong local_30 [2];
  char local_20;
  
  if ((param_1 == (WCHAR *)0x0) || (param_2 == (WCHAR *)0x0)) {
    puVar5 = __doserrno();
    *puVar5 = 0x16;
    FUN_14002d030();
    iVar4 = 0x7fffffff;
  }
  else {
    _LocaleUpdate::_LocaleUpdate((_LocaleUpdate *)&local_38,param_3);
    lVar6 = local_30[0];
    if (*(longlong *)(local_30[0] + 0x138) == 0) {
      iVar4 = __ascii_wcsicmp((ushort *)param_1,(ushort *)param_2);
    }
    else {
      do {
        WVar1 = *param_1;
        param_1 = param_1 + 1;
        if ((ushort)WVar1 < 0x100) {
          uVar7 = (ulonglong)(byte)WVar1;
          if (((&DAT_14005d8b2)[uVar7 * 2] & 1) != 0) {
            uVar7 = (ulonglong)*(byte *)(uVar7 + *(longlong *)(lVar6 + 0x110));
          }
          uVar2 = (ushort)uVar7;
        }
        else {
          FUN_140050000(WVar1,(__crt_locale_pointers *)local_30);
          lVar6 = local_30[0];
          uVar2 = extraout_AX;
        }
        WVar1 = *param_2;
        param_2 = param_2 + 1;
        if ((ushort)WVar1 < 0x100) {
          uVar7 = (ulonglong)(byte)WVar1;
          if (((&DAT_14005d8b2)[uVar7 * 2] & 1) != 0) {
            uVar7 = (ulonglong)*(byte *)(uVar7 + *(longlong *)(lVar6 + 0x110));
          }
          uVar3 = (ushort)uVar7;
        }
        else {
          FUN_140050000(WVar1,(__crt_locale_pointers *)local_30);
          lVar6 = local_30[0];
          uVar3 = extraout_AX_00;
        }
        iVar4 = (uint)uVar2 - (uint)uVar3;
      } while ((iVar4 == 0) && (uVar2 != 0));
    }
    if (local_20 != '\0') {
      *(uint *)(local_38 + 0x3a8) = *(uint *)(local_38 + 0x3a8) & 0xfffffffd;
    }
  }
  return iVar4;
}

