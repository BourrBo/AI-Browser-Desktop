// FUN_140026418 @ 140026418

/* WARNING: Function: __chkstk replaced with injection: alloca_probe */
/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_140026418(LPCWSTR param_1,uint param_2,char *param_3,int param_4,undefined8 param_5,
                       int param_6,UINT param_7,int param_8)

{
  longlong lVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  size_t sVar5;
  undefined4 extraout_var;
  ulonglong uVar6;
  ulonglong uVar7;
  undefined4 *puVar8;
  ulonglong uVar9;
  LPCWSTR lpSrcStr;
  undefined1 *puVar10;
  undefined1 *puVar11;
  undefined1 *puVar12;
  LPCWSTR lpWideCharStr;
  undefined1 auStackY_78 [32];
  undefined4 local_28 [2];
  ulonglong local_20;
  
  puVar10 = auStackY_78;
  puVar12 = auStackY_78;
  puVar11 = auStackY_78;
  local_20 = DAT_140071348 ^ (ulonglong)local_28;
  iVar3 = param_4;
  if (0 < param_4) {
    sVar5 = __strncnt(param_3,(longlong)param_4);
    iVar2 = (int)sVar5;
    iVar3 = iVar2 + 1;
    if (param_4 <= iVar2) {
      iVar3 = iVar2;
    }
  }
  iVar2 = MultiByteToWideChar(param_7,(-(uint)(param_8 != 0) & 8) + 1,param_3,iVar3,(LPWSTR)0x0,0);
  uVar6 = CONCAT44(extraout_var,iVar2);
  if (iVar2 == 0) goto LAB_1400266e8;
  uVar6 = (longlong)iVar2 * 2 + 0x10;
  uVar6 = -(ulonglong)((ulonglong)((longlong)iVar2 * 2) < uVar6) & uVar6;
  if (uVar6 == 0) {
    lpSrcStr = (LPCWSTR)0x0;
LAB_1400266ce:
    uVar6 = 0;
LAB_1400266d0:
    puVar12 = puVar11;
    if (lpSrcStr != (LPCWSTR)0x0) goto LAB_1400266d5;
  }
  else {
    if (uVar6 < 0x401) {
      uVar9 = uVar6 + 0xf;
      if (uVar9 <= uVar6) {
        uVar9 = 0xffffffffffffff0;
      }
      lVar1 = -(uVar9 & 0xfffffffffffffff0);
      puVar11 = auStackY_78 + lVar1;
      puVar10 = auStackY_78 + lVar1;
      puVar8 = (undefined4 *)((longlong)local_28 + lVar1);
      lpSrcStr = (LPCWSTR)0x0;
      if (puVar8 == (undefined4 *)0x0) goto LAB_1400266ce;
      *puVar8 = 0xcccc;
LAB_14002650d:
      lpSrcStr = (LPCWSTR)(puVar8 + 4);
      puVar11 = puVar10;
    }
    else {
      puVar8 = _malloc_base(uVar6);
      lpSrcStr = (LPCWSTR)0x0;
      puVar11 = auStackY_78;
      if (puVar8 != (undefined4 *)0x0) {
        *puVar8 = 0xdddd;
        goto LAB_14002650d;
      }
    }
    if (lpSrcStr == (LPCWSTR)0x0) goto LAB_1400266ce;
    *(int *)(puVar11 + 0x28) = iVar2;
    *(LPCWSTR *)(puVar11 + 0x20) = lpSrcStr;
    *(undefined8 *)(puVar11 + -8) = 0x140026538;
    iVar3 = MultiByteToWideChar(param_7,1,param_3,iVar3,*(LPWSTR *)(puVar11 + 0x20),
                                *(int *)(puVar11 + 0x28));
    if (iVar3 == 0) goto LAB_1400266ce;
    *(undefined8 *)(puVar11 + 0x40) = 0;
    *(undefined8 *)(puVar11 + 0x38) = 0;
    *(undefined8 *)(puVar11 + 0x30) = 0;
    *(undefined4 *)(puVar11 + 0x28) = 0;
    *(undefined8 *)(puVar11 + 0x20) = 0;
    *(undefined8 *)(puVar11 + -8) = 0x14002656f;
    iVar3 = LCMapStringEx(param_1,param_2,lpSrcStr,iVar2,*(LPWSTR *)(puVar11 + 0x20),
                          *(int *)(puVar11 + 0x28),*(LPNLSVERSIONINFO *)(puVar11 + 0x30),
                          *(LPVOID *)(puVar11 + 0x38),*(LPARAM *)(puVar11 + 0x40));
    uVar6 = (ulonglong)iVar3;
    if (iVar3 == 0) goto LAB_1400266ce;
    puVar12 = puVar11;
    if ((param_2 & 0x400) != 0) {
      if (param_6 == 0) goto LAB_1400266d5;
      if (iVar3 <= param_6) {
        *(undefined8 *)(puVar11 + 0x40) = 0;
        *(undefined8 *)(puVar11 + 0x38) = 0;
        *(undefined8 *)(puVar11 + 0x30) = 0;
        *(int *)(puVar11 + 0x28) = param_6;
        *(undefined8 *)(puVar11 + 0x20) = param_5;
        *(undefined8 *)(puVar11 + -8) = 0x1400265c8;
        iVar3 = LCMapStringEx(param_1,param_2,lpSrcStr,iVar2,*(LPWSTR *)(puVar11 + 0x20),
                              *(int *)(puVar11 + 0x28),*(LPNLSVERSIONINFO *)(puVar11 + 0x30),
                              *(LPVOID *)(puVar11 + 0x38),*(LPARAM *)(puVar11 + 0x40));
        if (iVar3 != 0) goto LAB_1400266d5;
      }
      goto LAB_1400266d0;
    }
    uVar9 = uVar6 * 2 + 0x10;
    uVar9 = -(ulonglong)(uVar6 * 2 < uVar9) & uVar9;
    if (uVar9 != 0) {
      if (uVar9 < 0x401) {
        uVar7 = uVar9 + 0xf;
        if (uVar7 <= uVar9) {
          uVar7 = 0xffffffffffffff0;
        }
        *(undefined8 *)(puVar11 + -8) = 0x14002660f;
        lVar1 = -(uVar7 & 0xfffffffffffffff0);
        puVar12 = puVar11 + lVar1;
        puVar8 = (undefined4 *)(puVar11 + lVar1 + 0x50);
        if (puVar8 == (undefined4 *)0x0) goto LAB_1400266d5;
        *puVar8 = 0xcccc;
        puVar11 = puVar11 + lVar1;
LAB_14002663b:
        lpWideCharStr = (LPCWSTR)(puVar8 + 4);
        puVar12 = puVar11;
      }
      else {
        *(undefined8 *)(puVar11 + -8) = 0x14002662d;
        puVar8 = _malloc_base(uVar9);
        lpWideCharStr = (LPCWSTR)0x0;
        if (puVar8 != (undefined4 *)0x0) {
          *puVar8 = 0xdddd;
          goto LAB_14002663b;
        }
      }
      if (lpWideCharStr != (LPCWSTR)0x0) {
        *(undefined8 *)(puVar12 + 0x40) = 0;
        *(undefined8 *)(puVar12 + 0x38) = 0;
        *(undefined8 *)(puVar12 + 0x30) = 0;
        *(int *)(puVar12 + 0x28) = iVar3;
        *(LPCWSTR *)(puVar12 + 0x20) = lpWideCharStr;
        *(undefined8 *)(puVar12 + -8) = 0x140026675;
        iVar2 = LCMapStringEx(param_1,param_2,lpSrcStr,iVar2,*(LPWSTR *)(puVar12 + 0x20),
                              *(int *)(puVar12 + 0x28),*(LPNLSVERSIONINFO *)(puVar12 + 0x30),
                              *(LPVOID *)(puVar12 + 0x38),*(LPARAM *)(puVar12 + 0x40));
        if (iVar2 != 0) {
          *(undefined8 *)(puVar12 + 0x38) = 0;
          *(undefined8 *)(puVar12 + 0x30) = 0;
          if (param_6 == 0) {
            *(undefined4 *)(puVar12 + 0x28) = 0;
            *(undefined8 *)(puVar12 + 0x20) = 0;
          }
          else {
            *(int *)(puVar12 + 0x28) = param_6;
            *(undefined8 *)(puVar12 + 0x20) = param_5;
          }
          *(undefined8 *)(puVar12 + -8) = 0x1400266b7;
          uVar4 = WideCharToMultiByte(param_7,0,lpWideCharStr,iVar3,*(LPSTR *)(puVar12 + 0x20),
                                      *(int *)(puVar12 + 0x28),*(LPCSTR *)(puVar12 + 0x30),
                                      *(LPBOOL *)(puVar12 + 0x38));
          uVar6 = (ulonglong)uVar4;
        }
        if (*(int *)(lpWideCharStr + -8) == 0xdddd) {
          *(undefined8 *)(puVar12 + -8) = 0x1400266ca;
          FUN_14002d0c8(lpWideCharStr + -8);
        }
      }
    }
LAB_1400266d5:
    if (*(int *)(lpSrcStr + -8) == 0xdddd) {
      *(undefined8 *)(puVar12 + -8) = 0x1400266e6;
      FUN_14002d0c8(lpSrcStr + -8);
    }
  }
  uVar6 = uVar6 & 0xffffffff;
LAB_1400266e8:
  *(undefined8 *)(puVar12 + -8) = 0x1400266f4;
  return uVar6;
}

