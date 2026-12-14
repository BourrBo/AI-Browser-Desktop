// FUN_140015710 @ 140015710

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

LPWSTR FUN_140015710(LPWSTR param_1,undefined8 *param_2)

{
  ulonglong uVar1;
  char *_Str;
  size_t sVar2;
  longlong lVar3;
  LPVOID pvVar4;
  byte ******ppppppbVar5;
  ulonglong uVar6;
  undefined1 auStackY_98 [32];
  byte *****local_58;
  undefined8 uStack_50;
  ulonglong local_48;
  ulonglong local_40;
  LPVOID local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  ulonglong uStack_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStackY_98;
  _Str = (char *)*param_2;
  local_58 = (byte *****)0x0;
  uStack_50 = 0;
  local_48 = 0;
  local_40 = 0;
  sVar2 = strlen(_Str);
  FUN_140001854(&local_58,(undefined8 *)_Str,sVar2);
  sVar2 = strlen("\\/");
  ppppppbVar5 = &local_58;
  if (0xf < local_40) {
    ppppppbVar5 = (byte ******)local_58;
  }
  lVar3 = FUN_140013584((byte *)ppppppbVar5,local_48,0xffffffffffffffff,&DAT_140056330,sVar2);
  if (lVar3 == -1) {
    FUN_140024a4c(param_1,(LPCSTR)&local_58);
    if (local_40 < 0x10) {
      return param_1;
    }
    ppppppbVar5 = (byte ******)local_58;
    if ((0xfff < local_40 + 1) &&
       (ppppppbVar5 = (byte ******)local_58[-1],
       (byte *)0x1f < (byte *)((longlong)local_58 + (-8 - (longlong)ppppppbVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
  }
  else {
    uVar1 = lVar3 + 1;
    local_38 = (LPVOID)0x0;
    uStack_30 = 0;
    local_28 = 0;
    uStack_20 = 0;
    if (local_48 < uVar1) {
                    /* WARNING: Subroutine does not return */
      FUN_14000ea34();
    }
    uVar6 = 0xffffffffffffffff;
    if (local_48 - uVar1 != 0xffffffffffffffff) {
      uVar6 = local_48 - uVar1;
    }
    ppppppbVar5 = &local_58;
    if (0xf < local_40) {
      ppppppbVar5 = (byte ******)local_58;
    }
    FUN_140001854(&local_38,(undefined8 *)((longlong)ppppppbVar5 + uVar1),uVar6);
    FUN_140024a4c(param_1,(LPCSTR)&local_38);
    if (0xf < uStack_20) {
      pvVar4 = local_38;
      if ((0xfff < uStack_20 + 1) &&
         (pvVar4 = *(LPVOID *)((longlong)local_38 + -8),
         0x1f < (ulonglong)((longlong)local_38 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar4);
    }
    local_28 = _DAT_140056300;
    uStack_20 = _UNK_140056308;
    local_38 = (LPVOID)((ulonglong)local_38 & 0xffffffffffffff00);
    if (local_40 < 0x10) {
      return param_1;
    }
    ppppppbVar5 = (byte ******)local_58;
    if ((0xfff < local_40 + 1) &&
       (ppppppbVar5 = (byte ******)local_58[-1],
       (byte *)0x1f < (byte *)((longlong)local_58 + (-8 - (longlong)ppppppbVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
  }
  thunk_FUN_14002d0c8(ppppppbVar5);
  return param_1;
}

