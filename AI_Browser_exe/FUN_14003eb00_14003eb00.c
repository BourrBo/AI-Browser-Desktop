// FUN_14003eb00 @ 14003eb00

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong FUN_14003eb00(longlong param_1,undefined8 param_2,wchar_t *param_3)

{
  __acrt_ptd *p_Var1;
  wchar_t wVar2;
  wchar_t wVar3;
  undefined8 uVar4;
  int *piVar5;
  errno_t eVar6;
  BOOL BVar7;
  int iVar8;
  __acrt_ptd *p_Var9;
  longlong extraout_RAX;
  undefined4 *puVar10;
  ushort *puVar11;
  wchar_t *pwVar12;
  undefined8 uVar13;
  short *psVar14;
  short *psVar15;
  longlong lVar16;
  longlong lVar17;
  uint uVar18;
  longlong lVar20;
  __acrt_ptd *p_Var21;
  undefined1 auStackY_368 [32];
  undefined4 local_328;
  undefined4 local_324;
  undefined *local_320;
  undefined8 local_318;
  wchar_t local_308;
  short local_306;
  short local_1f8 [88];
  WORD local_148 [128];
  ulonglong local_48;
  short *psVar19;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_368;
  p_Var9 = FUN_140040054();
  p_Var1 = p_Var9 + 0x2c8;
  p_Var21 = FUN_14003e0f8(param_3,(__acrt_ptd *)&local_308,0x83,local_1f8,0x55,&local_328);
  if (extraout_RAX != 0) {
    pwVar12 = &local_308;
    lVar16 = (longlong)p_Var21 * 0x20;
    lVar17 = *(longlong *)(lVar16 + 0x28 + param_1);
    lVar20 = lVar17 - (longlong)pwVar12;
    do {
      wVar2 = *pwVar12;
      wVar3 = *(wchar_t *)((longlong)pwVar12 + lVar20);
      if (wVar2 != wVar3) break;
      pwVar12 = pwVar12 + 1;
    } while (wVar3 != L'\0');
    if (wVar2 == wVar3) {
      return lVar17;
    }
    lVar17 = -1;
    do {
      lVar20 = lVar17;
      lVar17 = lVar20 + 1;
    } while ((&local_308)[lVar17] != L'\0');
    puVar10 = _malloc_base(lVar17 * 2 + 6);
    if (puVar10 != (undefined4 *)0x0) {
      local_320 = *(undefined **)(lVar16 + 0x28 + param_1);
      local_318 = *(undefined8 *)(param_1 + 0x128 + (longlong)p_Var21 * 8);
      local_324 = *(undefined4 *)(param_1 + 0xc);
      eVar6 = wcscpy_s((wchar_t *)(puVar10 + 1),lVar20 + 2,&local_308);
      psVar14 = (short *)0x0;
      if (eVar6 != 0) {
                    /* WARNING: Subroutine does not return */
        _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
      }
      *(undefined4 **)(lVar16 + 0x28 + param_1) = puVar10 + 1;
      if ((local_308 != L'C') || (psVar15 = psVar14, local_306 != 0)) {
        psVar15 = FUN_14003dd00((undefined1 (*) [32])local_1f8);
      }
      *(short **)(param_1 + 0x128 + (longlong)p_Var21 * 8) = psVar15;
      iVar8 = (int)p_Var21;
      if (iVar8 == 2) {
        *(undefined4 *)(param_1 + 0xc) = local_328;
        uVar13 = *(undefined8 *)(p_Var9 + 0x2e8);
        psVar15 = psVar14;
        psVar19 = psVar14;
        do {
          uVar18 = (uint)psVar19;
          if (*(int *)(param_1 + 0xc) == *(int *)(p_Var1 + (longlong)psVar15 * 8)) {
            if (uVar18 != 0) {
              *(undefined8 *)p_Var1 = *(undefined8 *)(p_Var1 + (longlong)(int)uVar18 * 8);
              *(undefined8 *)(p_Var1 + (longlong)(int)uVar18 * 8) = uVar13;
            }
            break;
          }
          uVar4 = *(undefined8 *)(p_Var1 + (longlong)psVar15 * 8);
          uVar18 = uVar18 + 1;
          psVar19 = (short *)(ulonglong)uVar18;
          *(undefined8 *)(p_Var1 + (longlong)psVar15 * 8) = uVar13;
          psVar15 = (short *)((longlong)psVar15 + 1);
          uVar13 = uVar4;
        } while ((longlong)psVar15 < 5);
        if (uVar18 == 5) {
          BVar7 = FUN_140047c18((__crt_locale_pointers *)0x0,1,
                                "\x01\x02\x03\x04\x05\x06\a\b\t\n\v\f\r\x0e\x0f\x10\x11\x12\x13\x14\x15\x16\x17\x18\x19\x1a\x1b\x1c\x1d\x1e\x1f !\"#$%&\'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\x7f"
                                ,0x7f,local_148,*(UINT *)(param_1 + 0xc),1);
          if (BVar7 == 0) {
            uVar18 = 0;
          }
          else {
            puVar11 = local_148;
            do {
              uVar18 = (int)psVar14 + 1;
              psVar14 = (short *)(ulonglong)uVar18;
              *puVar11 = *puVar11 & 0x1ff;
              puVar11 = puVar11 + 1;
            } while (uVar18 < 0x7f);
            iVar8 = memcmp(local_148,PTR_DAT_140071588,0xfe);
            uVar18 = (uint)(iVar8 == 0);
          }
          *(uint *)(p_Var9 + 0x2cc) = uVar18;
          *(undefined4 *)p_Var1 = *(undefined4 *)(param_1 + 0xc);
        }
        *(undefined4 *)(param_1 + 0x1c) = *(undefined4 *)(p_Var9 + 0x2cc);
      }
      else if (iVar8 == 1) {
        *(undefined4 *)(param_1 + 0x14) = local_328;
      }
      else if (iVar8 == 5) {
        *(undefined4 *)(param_1 + 0x18) = local_328;
      }
      iVar8 = (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1);
      if (iVar8 == 0) {
        if (local_320 != &DAT_140071708) {
          piVar5 = *(int **)(lVar16 + 0x38 + param_1);
          LOCK();
          iVar8 = *piVar5;
          *piVar5 = *piVar5 + -1;
          UNLOCK();
          if (iVar8 == 1) {
            FUN_1400403b4(*(LPVOID *)(lVar16 + 0x38 + param_1));
            FUN_1400403b4(*(LPVOID *)(lVar16 + 0x30 + param_1));
            FUN_1400403b4(*(LPVOID *)(param_1 + 0x128 + (longlong)p_Var21 * 8));
            *(undefined8 *)(lVar16 + 0x28 + param_1) = 0;
            *(undefined8 *)(param_1 + 0x128 + (longlong)p_Var21 * 8) = 0;
          }
        }
        *puVar10 = 1;
        *(undefined4 **)(lVar16 + 0x38 + param_1) = puVar10;
        return *(longlong *)(lVar16 + 0x28 + param_1);
      }
      *(undefined **)(lVar16 + 0x28 + param_1) = local_320;
      FUN_1400403b4(*(LPVOID *)(param_1 + 0x128 + (longlong)p_Var21 * 8));
      *(undefined8 *)(param_1 + 0x128 + (longlong)p_Var21 * 8) = local_318;
      FUN_1400403b4(puVar10);
      *(undefined4 *)(param_1 + 0xc) = local_324;
    }
  }
  return 0;
}

