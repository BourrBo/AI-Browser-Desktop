// thunk_FUN_1400495e0 @ 140049a20

char * thunk_FUN_1400495e0(char *param_1,int param_2)

{
  ulonglong uVar1;
  char cVar2;
  int iVar3;
  errno_t eVar4;
  ulong *puVar5;
  char *pcVar6;
  longlong lVar7;
  char *pcVar8;
  longlong *plVar9;
  char *_Dst;
  LPCWSTR pWVar10;
  longlong *plVar11;
  ulonglong uVar12;
  char *pcVar13;
  size_t _MaxCount;
  longlong lVar14;
  
  pcVar13 = (char *)0x0;
  if (param_1 == (char *)0x0) {
    puVar5 = __doserrno();
    *puVar5 = 0x16;
    return (char *)0xffffffffffffffff;
  }
  pcVar6 = FUN_140051dfc((ulonglong)param_1,'=');
  if ((pcVar6 == (char *)0x0) || (pcVar6 == param_1)) {
    puVar5 = __doserrno();
    *puVar5 = 0x16;
    FUN_1400403b4(param_1);
    return (char *)0xffffffffffffffff;
  }
  cVar2 = pcVar6[1];
  if (DAT_140073f40 == DAT_140073f58) {
    DAT_140073f40 = FUN_140049938(DAT_140073f40);
  }
  if (DAT_140073f40 == (longlong *)0x0) {
    if ((param_2 == 0) || (DAT_140073f48 == (LPVOID)0x0)) {
      if (cVar2 == '\0') goto LAB_140049696;
      DAT_140073f40 = _calloc_base(1,8);
      FUN_1400403b4((LPVOID)0x0);
      if (DAT_140073f40 != (longlong *)0x0) {
        if (DAT_140073f48 == (LPVOID)0x0) {
          DAT_140073f48 = _calloc_base(1,8);
          FUN_1400403b4((LPVOID)0x0);
          if (DAT_140073f48 == (LPVOID)0x0) goto LAB_140049692;
        }
LAB_140049731:
        if (DAT_140073f40 != (longlong *)0x0) goto LAB_14004973a;
      }
    }
    else {
      lVar7 = __dcrt_get_or_create_narrow_environment_nolock();
      if (lVar7 != 0) {
        if (DAT_140073f40 == DAT_140073f58) {
          DAT_140073f40 = FUN_140049938(DAT_140073f40);
        }
        goto LAB_140049731;
      }
      puVar5 = __doserrno();
      *puVar5 = 0x16;
    }
  }
  else {
LAB_14004973a:
    plVar9 = DAT_140073f40;
    _MaxCount = (longlong)pcVar6 - (longlong)param_1;
    pcVar8 = (char *)*DAT_140073f40;
    plVar11 = DAT_140073f40;
    while (pcVar8 != (char *)0x0) {
      iVar3 = _strnicoll(param_1,pcVar8,_MaxCount);
      if ((iVar3 == 0) &&
         ((*(char *)(_MaxCount + *plVar11) == '=' || (*(char *)(_MaxCount + *plVar11) == '\0')))) {
        uVar12 = (longlong)plVar11 - (longlong)plVar9 >> 3;
        goto LAB_140049789;
      }
      plVar11 = plVar11 + 1;
      pcVar8 = (char *)*plVar11;
    }
    uVar12 = -((longlong)plVar11 - (longlong)plVar9 >> 3);
LAB_140049789:
    pcVar8 = pcVar13;
    if ((-1 < (longlong)uVar12) && (*plVar9 != 0)) {
      FUN_1400403b4((LPVOID)plVar9[uVar12]);
      if (cVar2 == '\0') {
        for (; plVar9[uVar12] != 0; uVar12 = uVar12 + 1) {
          plVar9[uVar12] = plVar9[uVar12 + 1];
        }
        plVar9 = _recalloc_base(plVar9,uVar12,8);
        FUN_1400403b4((LPVOID)0x0);
        pcVar8 = param_1;
        if (plVar9 != (longlong *)0x0) {
          DAT_140073f40 = plVar9;
        }
      }
      else {
        plVar9[uVar12] = (longlong)param_1;
      }
LAB_140049848:
      if (param_2 == 0) {
LAB_1400498e8:
        FUN_1400403b4(pcVar8);
        return (char *)0x0;
      }
      lVar7 = -1;
      do {
        lVar14 = lVar7;
        lVar7 = lVar14 + 1;
      } while (param_1[lVar14 + 1] != '\0');
      _Dst = _calloc_base(lVar14 + 3,1);
      if (_Dst == (char *)0x0) {
        FUN_1400403b4((LPVOID)0x0);
      }
      else {
        eVar4 = strcpy_s(_Dst,lVar14 + 3,param_1);
        if (eVar4 != 0) {
                    /* WARNING: Subroutine does not return */
          _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
        }
        pcVar6[(longlong)_Dst - (longlong)param_1] = '\0';
        pWVar10 = FUN_140050528(_Dst,(LPCSTR)(-(ulonglong)(cVar2 != '\0') &
                                             (ulonglong)
                                             (pcVar6 + ((longlong)_Dst - (longlong)param_1) + 1)));
        if ((int)pWVar10 != 0) {
          FUN_1400403b4(_Dst);
          goto LAB_1400498e8;
        }
        puVar5 = __doserrno();
        *puVar5 = 0x2a;
        FUN_1400403b4(_Dst);
        pcVar13 = (char *)0xffffffff;
      }
      FUN_1400403b4(pcVar8);
      return pcVar13;
    }
    if (cVar2 == '\0') goto LAB_140049696;
    uVar1 = -uVar12 + 2;
    if ((-uVar12 <= uVar1) && (uVar1 < 0x1fffffffffffffff)) {
      plVar9 = _recalloc_base(plVar9,uVar1,8);
      FUN_1400403b4((LPVOID)0x0);
      if (plVar9 != (longlong *)0x0) {
        plVar9[-uVar12] = (longlong)param_1;
        plVar9[1 - uVar12] = 0;
        DAT_140073f40 = plVar9;
        goto LAB_140049848;
      }
    }
  }
LAB_140049692:
  pcVar13 = (char *)0xffffffffffffffff;
LAB_140049696:
  FUN_1400403b4(param_1);
  return (char *)((ulonglong)pcVar13 & 0xffffffff);
}

