// FUN_14001ba90 @ 14001ba90

void FUN_14001ba90(longlong param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  int iVar1;
  char *_Str1;
  undefined *puVar2;
  undefined8 *puVar3;
  undefined8 uVar4;
  undefined8 local_res10;
  undefined8 local_res18;
  undefined8 local_res20;
  
  local_res10 = param_2;
  local_res18 = param_3;
  local_res20 = param_4;
  _Str1 = common_getenv<char>("JPACKAGE_DEBUG");
  if (_Str1 != (char *)0x0) {
    iVar1 = strcmp(_Str1,"true");
    if (iVar1 == 0) {
      puVar2 = FUN_14003392c(2);
      puVar3 = (undefined8 *)FUN_140012ba8();
      uVar4 = 0;
      FUN_14003a07c(*puVar3,(longlong)puVar2,param_1,(undefined4 *)0x0,&local_res10);
      puVar2 = FUN_14003392c(2);
      FUN_14001b9a0((longlong)puVar2,0x140056d78,param_1,uVar4);
    }
  }
  return;
}

