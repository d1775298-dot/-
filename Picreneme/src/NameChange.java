import java.io.File;
import java.util.Scanner;

public class NameChange {
	@SuppressWarnings("unused")
	private record RenamePlan(File source, File destination, String newName) {}
	public static void main(String[] args) {
		
		
		
		
		String baseName;
		int digits;
		String answer;
		try (Scanner scanner = new Scanner(System.in)){
			//リネームするファイルの格納先フォルダを入力
			System.out.print("対象フォルダを入力:");
			
			String path = scanner.nextLine().trim();
			
			File folder = new File(path);
			
			System.out.print("存在" + folder.exists());
			System.out.print("フォルダ" + folder.isDirectory());
			
			File[] files = folder.listFiles();
			
			if(files == null) {
				System.out.print("フォルダが存在しないか取得できません");
				return;
			}
			System.out.print("新しいベース名を入力してください (EnterでRenamed) ：");
			String inputName = scanner.nextLine().trim();
			baseName = inputName.isEmpty() ? "Renamed" : inputName;
			//01 or 001 など2桁または3桁を指定
			System.out.print("連番の桁数を入力してください(例：2 , 3 / Enterで2桁)：");
			String inputDigits = scanner.nextLine().trim();
			if (inputDigits.isEmpty()) {
				digits = 2;
			}else {
				try {
					digits = Integer.parseInt(inputDigits);
					if(digits < 1) {
						System.out.print("1以上の数値を指定してください、2桁にします");
						digits = 2;
					}
				}catch(NumberFormatException e){
					System.out.print("数値として読み取っれなかったため、2桁にします");
					digits = 2;
				}
			}
			
			
		
		
		int count = 1;
		String format = "%s_%0" + digits + "d%s";
		java.util.List<RenamePlan> plans = new java.util.ArrayList<>();
		
		System.out.print("\n--- リネーム プレビュー ---");
		for(File file : files) {
			if (!file.isFile()) {
				continue;
			}
			
			String fileName = file.getName();
			int dotIndex = fileName.lastIndexOf('.');
			String ext = (dotIndex >= 0) ? fileName.substring(dotIndex): "";
			
			String newName = String.format(format, baseName, count, ext);
			File destFile = new File(file.getParent(), newName);
			
			System.out.print(fileName + "->" + newName);
			plans.add(new RenamePlan(file, destFile, newName));
			count++;
		}
			
			if(plans.isEmpty()) {
				//対象のパスにファイルが無い場合は以下のメッセージを返す
				System.out.print("リネーム対象のファイルが見つかりませんでした。");
				return;
			}
			
			System.out.print("\n上記の内容でリネームを実行しますか?(y/n):");
			
			answer = scanner.nextLine().trim().toLowerCase();
			
			if(!"y".equals(answer)) {
				//"y"以外を入力した場合はキャンセルを返す
				System.out.print("リネームをキャンセルします");
				return;
			}
			
			System.out.print("\n--- リネーム　実行結果 -----");
			for (RenamePlan plan : plans) {
				File source = plan.source();
				File destFile =  plan.destination();
				String newName = plan.newName();
			
			
			if(source.toPath().equals(destFile.toPath())) {
				System.out.print("同名のファイルがるためスキップ:" + newName);
			}else if(destFile.exists()) {
				System.out.print("同名のファイルがあるためスキップ:" + newName);
			}else if (source.renameTo(destFile)) {
				System.out.print("成功: " + source.getName() + " -> " + newName);
			}else {
				System.out.print("失敗: " + source.getName());
			}
			
			}
			}
		}
	}



		
	
	
	

