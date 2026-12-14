// __acrt_get_qualified_locale_downlevel @ 14004c86c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* Library Function - Single Match
    __acrt_get_qualified_locale_downlevel
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined8 __acrt_get_qualified_locale_downlevel(longlong param_1,UINT *param_2,LPWSTR param_3)

{
  short *psVar1;
  UINT _Val;
  BOOL BVar2;
  int iVar3;
  __acrt_ptd *p_Var4;
  __acrt_ptd *p_Var5;
  ulonglong uVar6;
  __acrt_ptd *p_Var7;
  longlong lVar8;
  undefined1 auStack_78 [32];
  undefined8 local_58;
  LCID local_50;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStack_78;
  p_Var4 = FUN_140040054();
  local_58 = 0;
  local_50 = 0;
  p_Var5 = FUN_140040054();
  p_Var7 = p_Var4 + 0xa0;
  *(undefined8 **)(p_Var5 + 0x3a0) = &local_58;
  psVar1 = (short *)(param_1 + 0x80);
  *(longlong *)(p_Var4 + 0x98) = param_1;
  *(short **)p_Var7 = psVar1;
  if ((psVar1 != (short *)0x0) && (*psVar1 != 0)) {
    TranslateName(0x140061940,DAT_140061ab0 + -1,(longlong *)p_Var7);
  }
  uVar6 = local_58 >> 0x20;
  local_58 = local_58 & 0xffffffff00000000;
  if ((*(short **)(p_Var4 + 0x98) == (short *)0x0) || (**(short **)(p_Var4 + 0x98) == 0)) {
    if ((*(short **)p_Var7 == (short *)0x0) || (**(short **)p_Var7 == 0)) {
      local_58 = CONCAT44((int)uVar6,0x104);
      local_50 = GetUserDefaultLCID();
      local_58 = CONCAT44(local_50,(uint)local_58);
    }
    else {
      p_Var7 = FUN_140040054();
      lVar8 = -1;
      do {
        lVar8 = lVar8 + 1;
      } while (*(short *)(*(longlong *)(p_Var7 + 0xa0) + lVar8 * 2) != 0);
      *(uint *)(p_Var7 + 0xb4) = (uint)(lVar8 == 3);
      EnumSystemLocalesW(FUN_14004c098,1);
      if ((local_58 & 4) == 0) {
        local_58 = local_58 & 0xffffffff00000000;
      }
    }
  }
  else {
    if ((*(short **)p_Var7 == (short *)0x0) || (**(short **)p_Var7 == 0)) {
      GetLcidFromLanguage((byte *)&local_58);
    }
    else {
      GetLcidFromLangCountry((uint *)&local_58);
    }
    if ((uint)local_58 != 0) goto LAB_14004c9f2;
    uVar6 = TranslateName(0x140061520,DAT_140061930 + -1,(longlong *)(p_Var4 + 0x98));
    if ((char)uVar6 != '\0') {
      if ((*(short **)p_Var7 == (short *)0x0) || (**(short **)p_Var7 == 0)) {
        GetLcidFromLanguage((byte *)&local_58);
      }
      else {
        GetLcidFromLangCountry((uint *)&local_58);
      }
    }
  }
  if ((uint)local_58 == 0) {
    return 0;
  }
LAB_14004c9f2:
  _Val = ProcessCodePage((wchar_t *)(-(ulonglong)(param_1 != 0) & param_1 + 0x100U),
                         (longlong)&local_58);
  if ((_Val != 0) && (BVar2 = IsValidCodePage(_Val & 0xffff), BVar2 != 0)) {
    BVar2 = IsValidLocale(local_58._4_4_,1);
    if (BVar2 != 0) {
      if (param_2 != (UINT *)0x0) {
        *param_2 = _Val;
      }
      FUN_140041d00(local_58._4_4_,(wchar_t *)(p_Var4 + 0x2f0),0x55,0);
      if (param_3 != (LPWSTR)0x0) {
        FUN_140041d00(local_58._4_4_,param_3 + 0x90,0x55,0);
        iVar3 = GetLocaleInfoW(local_58._4_4_,0x1001,param_3,0x40);
        if (iVar3 == 0) {
          return 0;
        }
        iVar3 = GetLocaleInfoW(local_50,0x1002,param_3 + 0x40,0x40);
        if (iVar3 == 0) {
          return 0;
        }
        _itow_s(_Val,param_3 + 0x80,0x10,10);
      }
      return 1;
    }
  }
  return 0;
}

