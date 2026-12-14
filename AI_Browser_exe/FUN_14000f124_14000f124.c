// FUN_14000f124 @ 14000f124

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong *
FUN_14000f124(undefined8 param_1,longlong *param_2,longlong *param_3,longlong *param_4,
             longlong param_5,uint *param_6,float *param_7)

{
  double dVar1;
  longlong lVar2;
  char cVar3;
  ulonglong uVar4;
  float fVar5;
  undefined1 auStackY_3a8 [32];
  uint local_378;
  ulong local_374;
  char *local_370;
  char local_368 [800];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_3a8;
  local_378 = 1000000000;
  uVar4 = FUN_14000b1b0(param_1,local_368,param_3,param_4,param_5,&local_378);
  if (local_368[0] != '\0') {
    fVar5 = FUN_14000e918((longlong)local_368,(longlong *)&local_370,(int)uVar4,&local_374);
    *param_7 = fVar5;
    if ((local_370 != local_368) && (local_374 == 0)) {
      if ((local_378 != 1000000000) && (local_378 != 0)) {
        dVar1 = FUN_14002ed8c((double)fVar5,local_378 << 2);
        *param_7 = (float)dVar1;
      }
      goto LAB_14000f1f3;
    }
  }
  *param_6 = 2;
  *param_7 = 0.0;
LAB_14000f1f3:
  cVar3 = FUN_1400106e0(param_3,param_4);
  if (cVar3 != '\0') {
    *param_6 = *param_6 | 1;
  }
  lVar2 = param_3[1];
  *param_2 = *param_3;
  param_2[1] = lVar2;
  return param_2;
}

