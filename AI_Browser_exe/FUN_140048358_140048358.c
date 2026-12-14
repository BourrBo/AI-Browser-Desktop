// FUN_140048358 @ 140048358

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_140048358(undefined8 *param_1,undefined8 *param_2)

{
  LPCWSTR lpFileName;
  byte bVar1;
  BOOL BVar2;
  ulong uVar3;
  ulong *puVar4;
  wchar_t *_Str;
  LPCWSTR pWVar5;
  ulonglong uVar6;
  HANDLE hFindFile;
  ulonglong uVar7;
  LPVOID pvVar8;
  ushort uVar9;
  longlong lVar10;
  longlong *plVar11;
  longlong lVar12;
  longlong *plVar13;
  short *psVar14;
  longlong *plVar15;
  undefined1 auStackY_2f8 [32];
  longlong *local_2c8;
  longlong *plStack_2c0;
  undefined8 local_2b8;
  ulonglong local_2b0;
  undefined8 *local_2a8;
  _WIN32_FIND_DATAW local_298;
  short *local_48;
  ulonglong local_40;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStackY_2f8;
  local_2a8 = param_2;
  if (param_2 == (undefined8 *)0x0) {
    puVar4 = __doserrno();
    *puVar4 = 0x16;
    FUN_14002d030();
    uVar7 = 0x16;
  }
  else {
    *param_2 = 0;
    _Str = (wchar_t *)*param_1;
    local_2c8 = (longlong *)0x0;
    plStack_2c0 = (longlong *)0x0;
    plVar11 = (longlong *)0x0;
    plVar13 = (longlong *)0x0;
    local_2b8 = 0;
    while (_Str != (wchar_t *)0x0) {
      local_48 = (short *)CONCAT26(local_48._6_2_,0x3f002a);
      pWVar5 = wcspbrk(_Str,(wchar_t *)&local_48);
      lpFileName = (LPCWSTR)*param_1;
      if (pWVar5 == (wchar_t *)0x0) {
        uVar6 = FUN_140048748((longlong)lpFileName,0,0,(longlong *)&local_2c8);
        plVar13 = local_2c8;
        uVar7 = uVar6 & 0xffffffff;
        plVar11 = plStack_2c0;
        if ((int)uVar6 != 0) {
          plVar11 = local_2c8;
          if (local_2c8 != plStack_2c0) {
            do {
              FUN_1400403b4((LPVOID)*plVar11);
              plVar11 = plVar11 + 1;
            } while (plVar11 != plStack_2c0);
          }
          goto LAB_14004865b;
        }
      }
      else {
        while ((pWVar5 != lpFileName &&
               ((0x2d < (ushort)(*pWVar5 + L'￑') ||
                ((0x200000000801U >> ((ulonglong)(ushort)(*pWVar5 + L'￑') & 0x3f) & 1) == 0))))) {
          pWVar5 = pWVar5 + -1;
        }
        if ((*pWVar5 != L':') || (pWVar5 == lpFileName + 1)) {
          uVar9 = *pWVar5 + L'￑';
          if ((0x2d < uVar9) || (bVar1 = 1, (0x200000000801U >> ((ulonglong)uVar9 & 0x3f) & 1) == 0)
             ) {
            bVar1 = 0;
          }
          hFindFile = FindFirstFileExW(lpFileName,FindExInfoStandard,&local_298,
                                       FindExSearchNameMatch,(LPVOID)0x0,0);
          if (hFindFile != (HANDLE)0xffffffffffffffff) {
            lVar12 = (longlong)plVar11 - (longlong)plVar13 >> 3;
            do {
              if (((local_298.cFileName[0] != L'.') ||
                  ((local_298.cFileName[1] != L'\0' &&
                   ((local_298.cFileName[1] != L'.' || (local_298.cFileName[2] != L'\0')))))) &&
                 (uVar7 = FUN_140048748((longlong)local_298.cFileName,(longlong)lpFileName,
                                        -(ulonglong)bVar1 &
                                        ((longlong)pWVar5 - (longlong)lpFileName >> 1) + 1U,
                                        (longlong *)&local_2c8), (int)uVar7 != 0)) {
                FindClose(hFindFile);
                goto LAB_1400485b8;
              }
              BVar2 = FindNextFileW(hFindFile,&local_298);
              plVar11 = plStack_2c0;
              plVar13 = local_2c8;
            } while (BVar2 != 0);
            lVar10 = (longlong)plStack_2c0 - (longlong)local_2c8 >> 3;
            if (lVar12 != lVar10) {
              FUN_140050100((undefined1 *)(local_2c8 + lVar12),lVar10 - lVar12,8,&LAB_140048344);
            }
            FindClose(hFindFile);
            goto LAB_14004857d;
          }
        }
        uVar7 = FUN_140048748((longlong)lpFileName,0,0,(longlong *)&local_2c8);
        plVar11 = plStack_2c0;
        plVar13 = local_2c8;
        if ((int)uVar7 != 0) {
LAB_1400485b8:
          plVar13 = local_2c8;
          uVar7 = uVar7 & 0xffffffff;
          plVar11 = local_2c8;
          if (local_2c8 != plStack_2c0) {
            do {
              FUN_1400403b4((LPVOID)*plVar11);
              plVar11 = plVar11 + 1;
            } while (plVar11 != plStack_2c0);
          }
          goto LAB_14004865b;
        }
      }
LAB_14004857d:
      param_1 = param_1 + 1;
      _Str = (wchar_t *)*param_1;
    }
    uVar7 = ((longlong)plVar11 - (longlong)plVar13 >> 3) + 1;
    local_2b0 = 0;
    for (plVar15 = plVar13; plVar15 != plVar11; plVar15 = plVar15 + 1) {
      lVar12 = -1;
      do {
        lVar12 = lVar12 + 1;
      } while (*(short *)(*plVar15 + lVar12 * 2) != 0);
      local_2b0 = local_2b0 + 1 + lVar12;
    }
    pvVar8 = __acrt_allocate_buffer_for_argv(uVar7,local_2b0,2);
    if (pvVar8 == (LPVOID)0x0) {
      FUN_1400403b4((LPVOID)0x0);
      for (plVar15 = plVar13; plVar15 != plVar11; plVar15 = plVar15 + 1) {
        FUN_1400403b4((LPVOID)*plVar15);
      }
      uVar7 = 0xffffffff;
LAB_14004865b:
      FUN_1400403b4(plVar13);
    }
    else {
      psVar14 = (short *)((longlong)pvVar8 + uVar7 * 8);
      local_48 = psVar14;
      if (plVar13 != plVar11) {
        plVar15 = plVar13;
        do {
          lVar12 = -1;
          do {
            lVar10 = lVar12;
            lVar12 = lVar10 + 1;
          } while (*(short *)(*plVar15 + lVar12 * 2) != 0);
          lVar10 = lVar10 + 2;
          uVar3 = FUN_140049c3c(psVar14,local_2b0 - ((longlong)psVar14 - (longlong)local_48 >> 1),
                                *plVar15,lVar10);
          if (uVar3 != 0) {
                    /* WARNING: Subroutine does not return */
            _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
          }
          *(short **)((longlong)plVar15 + ((longlong)pvVar8 - (longlong)plVar13)) = psVar14;
          plVar15 = plVar15 + 1;
          psVar14 = psVar14 + lVar10;
        } while (plVar15 != plVar11);
      }
      *local_2a8 = pvVar8;
      FUN_1400403b4((LPVOID)0x0);
      for (plVar15 = plVar13; plVar15 != plVar11; plVar15 = plVar15 + 1) {
        FUN_1400403b4((LPVOID)*plVar15);
      }
      FUN_1400403b4(plVar13);
      uVar7 = 0;
    }
  }
  return uVar7;
}

