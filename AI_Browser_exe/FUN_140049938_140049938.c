// FUN_140049938 @ 140049938

LPVOID FUN_140049938(longlong *param_1)

{
  char *_Dst;
  longlong *plVar1;
  longlong lVar2;
  errno_t eVar3;
  LPVOID pvVar4;
  longlong lVar5;
  LPVOID pvVar6;
  longlong lVar7;
  longlong lVar8;
  
  if (param_1 == (longlong *)0x0) {
    pvVar4 = (LPVOID)0x0;
  }
  else {
    lVar7 = 0;
    lVar5 = *param_1;
    plVar1 = param_1;
    while (lVar5 != 0) {
      lVar7 = lVar7 + 1;
      plVar1 = plVar1 + 1;
      lVar5 = *plVar1;
    }
    pvVar4 = _calloc_base(lVar7 + 1,8);
    if (pvVar4 == (LPVOID)0x0) {
LAB_140049a17:
                    /* WARNING: Subroutine does not return */
      FUN_14003c6dc();
    }
    lVar5 = *param_1;
    if (lVar5 != 0) {
      lVar7 = (longlong)pvVar4 - (longlong)param_1;
      do {
        lVar2 = -1;
        do {
          lVar8 = lVar2;
          lVar2 = lVar8 + 1;
        } while (*(char *)(lVar5 + lVar8 + 1) != '\0');
        pvVar6 = _calloc_base(lVar8 + 2,1);
        *(LPVOID *)(lVar7 + (longlong)param_1) = pvVar6;
        FUN_1400403b4((LPVOID)0x0);
        _Dst = *(char **)(lVar7 + (longlong)param_1);
        if (_Dst == (char *)0x0) goto LAB_140049a17;
        eVar3 = strcpy_s(_Dst,lVar8 + 2,(char *)*param_1);
        if (eVar3 != 0) {
                    /* WARNING: Subroutine does not return */
          _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
        }
        param_1 = param_1 + 1;
        lVar5 = *param_1;
      } while (lVar5 != 0);
    }
    FUN_1400403b4((LPVOID)0x0);
  }
  return pvVar4;
}

