// FUN_14003de64 @ 14003de64

undefined8 FUN_14003de64(undefined1 (*param_1) [32],wchar_t *param_2)

{
  wchar_t wVar1;
  ulong uVar2;
  size_t sVar3;
  undefined1 (*pauVar4) [32];
  longlong lVar5;
  uint uVar6;
  
  FUN_140028d10(param_1,0,0x1ca);
  uVar6 = 0;
  if (*param_2 != L'\0') {
    if ((*param_2 != L'.') || (param_2[1] == L'\0')) {
      do {
        sVar3 = wcscspn(param_2,L"_.,");
        if (sVar3 == 0) {
          return 0xffffffff;
        }
        wVar1 = param_2[sVar3];
        if (uVar6 == 0) {
          if (0x3f < sVar3) {
            return 0xffffffff;
          }
          uVar2 = FUN_140049c3c((short *)param_1,0x40,(longlong)param_2,sVar3);
          if (uVar2 != 0) goto LAB_14003dfb5;
          uVar6 = (uint)(wVar1 == L'.');
        }
        else {
          if (uVar6 == 1) {
            if (0x3f < sVar3) {
              return 0xffffffff;
            }
            if (wVar1 == L'_') {
              return 0xffffffff;
            }
            pauVar4 = param_1 + 4;
            lVar5 = 0x40;
          }
          else {
            if (uVar6 != 2) {
              return 0xffffffff;
            }
            if (0xf < sVar3) {
              return 0xffffffff;
            }
            if ((wVar1 != L'\0') && (wVar1 != L',')) {
              return 0xffffffff;
            }
            pauVar4 = param_1 + 8;
            lVar5 = 0x10;
          }
          uVar2 = FUN_140049c3c((short *)pauVar4,lVar5,(longlong)param_2,sVar3);
          if (uVar2 != 0) goto LAB_14003dfb5;
        }
        if (wVar1 == L',') {
          return 0;
        }
        if (wVar1 == L'\0') {
          return 0;
        }
        param_2 = param_2 + sVar3 + 1;
        uVar6 = uVar6 + 1;
      } while( true );
    }
    uVar2 = FUN_140049c3c((short *)(param_1 + 8),0x10,(longlong)(param_2 + 1),0xf);
    if (uVar2 != 0) {
LAB_14003dfb5:
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
    *(undefined2 *)(param_1[8] + 0x1e) = 0;
  }
  return 0;
}

